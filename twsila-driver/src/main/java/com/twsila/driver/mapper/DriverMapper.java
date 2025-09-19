package com.twsila.driver.mapper;

import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.driver.dto.UpdateDriverDto;
import com.twsila.common.entity.Driver;
import com.twsila.persistence.repository.lookup.RegistrationStatusRepository;
import com.twsila.common.enums.DriverStatusEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@RequiredArgsConstructor
public class DriverMapper {
    private final RegistrationStatusRepository registrationStatusRepository;
    public Driver fromUpdateDtoToEntity(UpdateDriverDto updateDriverDto, Driver oldDriver) {
        return Driver.builder()
                .id(oldDriver.getId())
                .firstName(updateDriverDto.getFirstName() != null ? updateDriverDto.getFirstName().trim() : oldDriver.getFirstName())
                .lastName(updateDriverDto.getLastName() != null ? updateDriverDto.getLastName() : oldDriver.getLastName())
                .email(updateDriverDto.getEmail() != null ? updateDriverDto.getEmail() : oldDriver.getEmail())
                .mobile(oldDriver.getMobile())
                .dateOfBirth(updateDriverDto.getDateOfBirth() != null && TwsilaUtils.isValidTimestamp(updateDriverDto.getDateOfBirth()) ? updateDriverDto.getDateOfBirth() : oldDriver.getDateOfBirth())
                .vehicleDriverNatIdExpiryDate(updateDriverDto.getVehicleDriverNatIdExpiryDate() != null ?
                        updateDriverDto.getVehicleDriverNatIdExpiryDate() : oldDriver.getVehicleDriverNatIdExpiryDate())
                .licenseExpiryDate(updateDriverDto.getLicenseExpiryDate() != null ? updateDriverDto.getLicenseExpiryDate().trim() : oldDriver.getLicenseExpiryDate())
                .nationalId(updateDriverDto.getNationalId() != null ? updateDriverDto.getNationalId().trim() : oldDriver.getNationalId())
                .nationalIdExpiryDate(updateDriverDto.getNationalIdExpiryDate() != null ? updateDriverDto.getNationalIdExpiryDate().trim() : oldDriver.getNationalIdExpiryDate())
                .vehicleDocExpiryDate(updateDriverDto.getVehicleDocExpiryDate() != null ? updateDriverDto.getVehicleDocExpiryDate().trim() : oldDriver.getVehicleDocExpiryDate())
                .vehicleOwnerNatIdExpiryDate(updateDriverDto.getVehicleOwnerNatIdExpiryDate() != null ?
                        updateDriverDto.getVehicleOwnerNatIdExpiryDate().trim() : oldDriver.getVehicleOwnerNatIdExpiryDate())
                .vehicleDriverNatIdExpiryDate(updateDriverDto.getVehicleDriverNatIdExpiryDate() != null ?
                        updateDriverDto.getVehicleDriverNatIdExpiryDate().trim() : oldDriver.getVehicleDriverNatIdExpiryDate())
                .registrationStatus(registrationStatusRepository.findById(TwsilaUtils.PENDING_REGISTRATION_STATUS)
                        .orElseThrow(() -> new GeneralValidationException("Registration status not found")))
                .gender(updateDriverDto.getGender() != null? updateDriverDto.getGender() : oldDriver.getGender())
                .serviceTypes(updateDriverDto.getServiceTypes() != null? TwsilaUtils.serviceTypeConverter(updateDriverDto.getServiceTypes()): oldDriver.getServiceTypes())
                .vehicleType(updateDriverDto.getVehicleType() != null? updateDriverDto.getVehicleType(): oldDriver.getVehicleType())
                .carModel(updateDriverDto.getCarModel() != null? updateDriverDto.getCarModel(): oldDriver.getCarModel())
                .carManufacturer(updateDriverDto.getCarManufacturer() != null? updateDriverDto.getCarManufacturer(): oldDriver.getCarManufacturer())
                .canTransportGoods(updateDriverDto.getCanTransportGoods() != null? updateDriverDto.getCanTransportGoods(): oldDriver.isCanTransportGoods())
                .canTransportFrozen(updateDriverDto.getCanTransportFrozen() != null? updateDriverDto.getCanTransportFrozen(): oldDriver.isCanTransportFrozen())
                .canTransportFurniture(updateDriverDto.getCanTransportFurniture() != null? updateDriverDto.getCanTransportFurniture(): oldDriver.isCanTransportFurniture())
                .hasPacking(updateDriverDto.getHasPacking() != null? updateDriverDto.getHasPacking(): oldDriver.isHasPacking())
                .hasAssembly(updateDriverDto.getHasAssembly() != null? updateDriverDto.getHasAssembly(): oldDriver.isHasAssembly())
                .hasLifting(updateDriverDto.getHasLifting() != null? updateDriverDto.getHasLifting(): oldDriver.isHasLifting())
                .hasLoading(updateDriverDto.getHasLoading() != null? updateDriverDto.getHasLoading(): oldDriver.isHasLoading())
                .hasOtherTanks(updateDriverDto.getHasOtherTanks() != null? updateDriverDto.getHasOtherTanks(): oldDriver.isHasOtherTanks())
                .hasWaterTank(updateDriverDto.getHasWaterTank() != null? updateDriverDto.getHasWaterTank(): oldDriver.isHasWaterTank())
                .plateNumber(updateDriverDto.getPlateNumber() != null? updateDriverDto.getPlateNumber() : oldDriver.getPlateNumber())
                .driverStatus(DriverStatusEnum.AVAILABLE)
                .numberOfPassengers(updateDriverDto.getNumberOfPassengers() != null? updateDriverDto.getNumberOfPassengers(): oldDriver.getNumberOfPassengers())
                .countryCode(updateDriverDto.getCountryCode() != null? updateDriverDto.getCountryCode(): oldDriver.getCountryCode())
                .tankType(updateDriverDto.getTankType() != null? updateDriverDto.getTankType(): oldDriver.getTankType())
                .truckType(updateDriverDto.getTruckType() != null? updateDriverDto.getTruckType(): oldDriver.getTruckType())
                .images(new ArrayList<>(oldDriver.getImages()))
                .vehicleYearOfManufacture(updateDriverDto.getYearOfManufacture() != null? updateDriverDto.getYearOfManufacture() : oldDriver.getVehicleYearOfManufacture())
                .build();
    }
}
