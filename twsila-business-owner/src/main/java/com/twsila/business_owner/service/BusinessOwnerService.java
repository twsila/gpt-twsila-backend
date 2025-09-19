package com.twsila.business_owner.service;

import com.twsila.business_owner.dto.BusinessOwnerDto;
import com.twsila.business_owner.dto.UpdateBusinessOwnerDto;
import com.twsila.business_owner.mapper.BusinessOwnerMapper;
import com.twsila.common.constant.TwsilaConstants;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralFileException;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.service.FileService;
import com.twsila.common.enums.UserType;
import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.entity.related_entity.BusinessOwnerImage;
import com.twsila.persistence.repository.BusinessOwnerRepository;
import com.twsila.persistence.repository.lookup.RegistrationStatusRepository;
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
public class BusinessOwnerService {
    private final BusinessOwnerRepository businessOwnerRepository;
    private final FileService fileService;
    private final RegistrationStatusRepository registrationStatusRepository;
    private final AuthService authService;
    private final BusinessOwnerMapper businessOwnerMapper;

    public BusinessOwner findById(Long id) {
        Optional<BusinessOwner> businessOwner = businessOwnerRepository.findById(id);
        if (businessOwner.isPresent()) {
            return businessOwner.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }

    public boolean isExistByMobileAndIsDeletedFalse(String mobile) {
        return businessOwnerRepository.existsByMobileAndIsDeletedFalse(mobile);
    }

    public BusinessOwner validateAndPersist(BusinessOwner businessOwner) {
        if (!Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$").matcher(businessOwner.getEmail()).matches()) {
            throw new GeneralValidationException(TwsilaErrorCodes.EMAIL_NOT_VALID);
        }

        if (!Pattern.compile("^(M|F|)$").matcher(businessOwner.getGender()).matches()) {
            throw new GeneralValidationException(TwsilaErrorCodes.GENDER_NOT_VALID);
        }

        return businessOwnerRepository.save(businessOwner);

    }

    public BusinessOwner register(BusinessOwnerDto businessOwnerDto) throws IOException {
        if (isExistByMobileAndIsDeletedFalse(businessOwnerDto.getMobile())) {
            throw new GeneralUserException(TwsilaErrorCodes.USER_ALREADY_EXIST);
        }
        TwsilaUtils.validateCommons(businessOwnerDto.getFirstName(), businessOwnerDto.getLastName(), businessOwnerDto.getEmail());
        BusinessOwner businessOwner = businessOwnerDto.toEntity();
        businessOwner.setRegistrationStatus(registrationStatusRepository.findById(TwsilaUtils.PENDING_REGISTRATION_STATUS)
                .orElseThrow(() -> new GeneralValidationException("Registration status not found")));

        businessOwnerRepository.findByMobile(businessOwnerDto.getMobile()).ifPresent(bo -> businessOwner.setId(bo.getId()));
        Long userId = validateAndPersist(businessOwner).getId();

        List<BusinessOwnerImage> images = new ArrayList<>();

        long totalImagesSize = 0L;

        for (MultipartFile multipartFile : businessOwnerDto.getBusinessEntityImages()) {
            BusinessOwnerImage businessOwnerImage = BusinessOwnerImage
                    .builder()
                    .imageName(multipartFile.getOriginalFilename())
                    .url(fileService.generateFileUrl(TwsilaUtils.BO_PREFIX + userId, multipartFile.getOriginalFilename()))
                    .businessOwner(businessOwner)
                    .build();
            totalImagesSize += multipartFile.getSize();
            images.add(businessOwnerImage);
        }
        if (totalImagesSize > TwsilaConstants.MEGA_BYTE * TwsilaConstants.NUMBER_OF_MEGA_BYTES) {
            throw new GeneralFileException(TwsilaErrorCodes.FILE_SIZE_EXCEEDED);
        }
        businessOwner.getImages().addAll(images);
        businessOwnerRepository.save(businessOwner);
        fileService.uploadFiles(businessOwnerDto.getBusinessEntityImages(), TwsilaUtils.BO_PREFIX + userId);
        return businessOwner;
    }

    public BusinessOwner businessOwnerUpdateProfile(UpdateBusinessOwnerDto updateOwnerDto) throws IOException {
        BusinessOwner businessOwner = businessOwnerRepository.findById(updateOwnerDto.getId()).orElseThrow(
                () -> new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST));

        String firstName = updateOwnerDto.getFirstName().trim();
        String lastName = updateOwnerDto.getLastName().trim();
        String email = updateOwnerDto.getEmail().trim();
        TwsilaUtils.validateCommons(firstName, lastName, email);

        BusinessOwner updatedBusinessOwner = businessOwnerMapper.fromUpdateDtoToEntity(updateOwnerDto, businessOwner);

        if (updateOwnerDto.getBusinessEntityImages() != null && !updateOwnerDto.getBusinessEntityImages().isEmpty()) {
            long totalImagesSize = updateOwnerDto.getBusinessEntityImages().stream().mapToLong(MultipartFile::getSize).sum();
            if (totalImagesSize > TwsilaConstants.MEGA_BYTE * TwsilaConstants.NUMBER_OF_MEGA_BYTES) {
                throw new GeneralFileException(TwsilaErrorCodes.FILE_SIZE_EXCEEDED);
            }

            fileService.uploadFiles(updateOwnerDto.getBusinessEntityImages(), TwsilaUtils.BO_PREFIX + updateOwnerDto.getId());
        }
        authService.logoutUser(updateOwnerDto.getId(), UserType.BUSINESS_OWNER);
        return updatedBusinessOwner;
    }
}
