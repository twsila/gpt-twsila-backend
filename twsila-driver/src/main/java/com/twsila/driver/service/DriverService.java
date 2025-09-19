package com.twsila.driver.service;

import com.twsila.common.constant.TwsilaConstants;
import com.twsila.common.dto.BasicMobileNumberDto;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralFileException;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.service.FileService;
import com.twsila.persistence.service.IconService;
import com.twsila.driver.dto.*;
import com.twsila.driver.mapper.DriverMapper;
import com.twsila.persistence.repository.lookup.ServiceTypeLookupRepository;
import com.twsila.persistence.repository.VehicleRepository;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.related_entity.DriverImage;
import com.twsila.persistence.repository.DriverRepository;
import com.twsila.persistence.repository.lookup.RegistrationStatusRepository;
import com.twsila.common.enums.ServiceType;
import com.twsila.common.enums.UserType;
import com.twsila.security.authentication.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.regex.Pattern;


@Service
@Transactional
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;
    private final ServiceTypeLookupRepository serviceTypeLookupRepository;
    private final VehicleRepository vehicleRepository;
    private final IconService iconService;
    private final FileService fileService;
    private final RegistrationStatusRepository registrationStatusRepository;
    private final AuthService authService;
    private final DriverMapper driverMapper;

    public Driver findById(Long id) {
        Optional<Driver> driver = driverRepository.findDriverById(id);
        if (driver.isPresent()) {
            return driver.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }


    public Driver findByMobile(String mobile) {
        Optional<Driver> driver = driverRepository.findByMobile(mobile);
        if (driver.isPresent()) {
            return driver.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }

    public boolean isExistByMobileAndIsDeletedFalse(String mobile) {
        return driverRepository.existsByMobileAndIsDeletedFalse(mobile);
    }

    public Driver validateAndPersist(Driver driver) {
        if (!Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$").matcher(driver.getEmail()).matches())
            throw new GeneralValidationException(TwsilaErrorCodes.EMAIL_NOT_VALID);

        if (!Pattern.compile("^(M|F|)$").matcher(driver.getGender()).matches())
            throw new GeneralValidationException(TwsilaErrorCodes.GENDER_NOT_VALID);

        if (driver.getServiceTypes().contains(ServiceType.PERSONS) && vehicleRepository.findById(driver.getVehicleType().getId()).isEmpty()) {
            throw new GeneralValidationException(TwsilaErrorCodes.VEHICLE_TYPE_NOT_FOUND);
        }
        return driverRepository.save(driver);
    }

    public Driver register(DriverDto driverDto) throws IOException {
        if (isExistByMobileAndIsDeletedFalse(driverDto.getMobile())) {
            throw new GeneralUserException(TwsilaErrorCodes.USER_ALREADY_EXIST);
        }
        TwsilaUtils.validateCommons(driverDto.getFirstName(), driverDto.getLastName(), driverDto.getEmail());
        Driver driver = driverDto.toEntity();
        driver.setRegistrationStatus(registrationStatusRepository.findById(TwsilaUtils.PENDING_REGISTRATION_STATUS)
                .orElseThrow(() -> new GeneralValidationException("Registration status not found")));

        driverRepository.findByMobile(driverDto.getMobile()).ifPresent(d -> driver.setId(d.getId()));
        Long userId = validateAndPersist(driver).getId();

        List<DriverImage> images = new ArrayList<>();
        long totalImagesSize = 0L;

        for (MultipartFile multipartFile : driverDto.getDriverImages()) {
            DriverImage driverImage = DriverImage
                    .builder()
                    .imageName(multipartFile.getOriginalFilename())
                    .url(fileService.generateFileUrl(TwsilaUtils.DRIVER_PREFIX + userId, multipartFile.getOriginalFilename()))
                    .driver(driver)
                    .build();
            totalImagesSize += multipartFile.getSize();
            images.add(driverImage);
        }
        if (totalImagesSize > TwsilaConstants.MEGA_BYTE * TwsilaConstants.NUMBER_OF_MEGA_BYTES) {
            throw new GeneralFileException(TwsilaErrorCodes.FILE_SIZE_EXCEEDED);
        }
        driver.getImages().addAll(images);

        driverRepository.save(driver);
        fileService.uploadFiles(driverDto.getDriverImages(), TwsilaUtils.DRIVER_PREFIX + userId);
        return driver;
    }

    public Driver updateProfile(UpdateDriverDto updateDriverDto) throws IOException {
        Driver driver = driverRepository.findById(updateDriverDto.getId()).orElseThrow(
                () -> new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST));

        String firstName = updateDriverDto.getFirstName().trim();
        String lastName = updateDriverDto.getLastName().trim();
        String email = updateDriverDto.getEmail().trim();
        TwsilaUtils.validateCommons(firstName, lastName, email);

        Driver updatedDriver = driverMapper.fromUpdateDtoToEntity(updateDriverDto, driver);

        if(updateDriverDto.getDriverImages() != null && !updateDriverDto.getDriverImages().isEmpty()) {
            long totalImagesSize = updateDriverDto.getDriverImages().stream().mapToLong(MultipartFile::getSize).sum();
            if (totalImagesSize > TwsilaConstants.MEGA_BYTE * TwsilaConstants.NUMBER_OF_MEGA_BYTES) {
                throw new GeneralFileException(TwsilaErrorCodes.FILE_SIZE_EXCEEDED);
            }
            fileService.uploadFiles(updateDriverDto.getDriverImages(), TwsilaUtils.DRIVER_PREFIX + updateDriverDto.getId());
        }
        authService.logoutUser(updateDriverDto.getId(), UserType.DRIVER);
        return updatedDriver;
    }

    public VehicleTypeMapEntry getVehicleTypes() {
        return new VehicleTypeMapEntry(vehicleRepository.findByServiceType(ServiceType.PERSONS), iconService.findById(5L), "Persons Transportation", "نقل أفراد");
    }

    public ServiceTypeLookupMapEntry getServiceTypes() {
        return new ServiceTypeLookupMapEntry(serviceTypeLookupRepository.findAll(), iconService.findById(4L), "Asset Transportation", "نقل مقتنيات");
    }

    public List<Driver> findAllByMobileLike(BasicMobileNumberDto basicMobileNumberDto) {
        return driverRepository.findDriversNotInNetworkByMobileLike("%" + basicMobileNumberDto.getMobileNumber() + "%");
    }

    public List<Driver> findByBusinessOwnerId(Long businessOwnerId) {
        return driverRepository.findByBusinessOwner(businessOwnerId);
    }
}
