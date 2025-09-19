package com.twsila.driver.dto;

import com.twsila.common.entity.Driver;
import com.twsila.common.entity.related_entity.*;
import com.twsila.common.entity.lookup.TankType;
import com.twsila.common.enums.CountryCode;
import com.twsila.common.enums.DriverStatusEnum;
import com.twsila.common.util.TwsilaUtils;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DriverDto {

    private String firstName;
    private String lastName;
    private String mobile;
    private String email;
    private String gender;
    private String dateOfBirth;
    private String serviceTypes;
    private Long registrationStatus;
    private VehicleType vehicleType;
    private TruckType truckType;
    private NumberOfPassengers numberOfPassengers;
    private CarManufacturer carManufacturer;
    private CarModel carModel;
    private boolean canTransportFurniture;
    private boolean canTransportGoods;
    private boolean canTransportFrozen;
    private boolean hasWaterTank;
    private boolean hasOtherTanks;
    private boolean hasPacking;
    private boolean hasLoading;
    private boolean hasAssembly;
    private boolean hasLifting;
    private String plateNumber;
    private List<MultipartFile> driverImages;
    private boolean isAcknowledged;
    private double rating;
    private CountryCode countryCode;
    private TankType tankType;
    private String nationalId;
    private String vehicleDocExpiryDate;
    private String vehicleOwnerNatIdExpiryDate;
    private String vehicleDriverNatIdExpiryDate;
    private String licenseExpiryDate;
    private String nationalIdExpiryDate;
    private String yearOfManufacture;

    public Driver toEntity() {
        return Driver
                .builder()
                .firstName(this.firstName)
                .lastName(this.lastName)
                .mobile(this.mobile)
                .email(this.email.trim())
                .gender(this.gender)
                .dateOfBirth(this.getDateOfBirth() != null && TwsilaUtils.isValidTimestamp(this.getDateOfBirth()) ? this.getDateOfBirth() : null)
                .serviceTypes(TwsilaUtils.serviceTypeConverter(this.serviceTypes))
                .vehicleType(this.vehicleType)
                .carModel(this.carModel)
                .carManufacturer(this.carManufacturer)
                .canTransportGoods(this.canTransportGoods)
                .canTransportFrozen(this.canTransportFrozen)
                .canTransportFurniture(this.canTransportFurniture)
                .hasPacking(this.hasPacking)
                .hasAssembly(this.hasAssembly)
                .hasLifting(this.hasLifting)
                .hasLoading(this.hasLoading)
                .hasOtherTanks(this.hasOtherTanks)
                .hasWaterTank(this.hasWaterTank)
                .plateNumber(this.plateNumber)
                .isAcknowledged(this.isAcknowledged)
//                .registrationStatus(RegistrationStatus.PENDING)
                .rating(-1)
                .driverStatus(DriverStatusEnum.AVAILABLE)
                .numberOfPassengers(this.numberOfPassengers)
                .truckType(this.truckType == null || this.truckType.getId() == -1? null: this.truckType)
                .countryCode(this.countryCode)
                .tankType(this.tankType)
                .images(new ArrayList<>())
                .nationalId(this.nationalId)
                .vehicleDocExpiryDate(this.vehicleDocExpiryDate)
                .vehicleOwnerNatIdExpiryDate(this.vehicleOwnerNatIdExpiryDate)
                .vehicleDriverNatIdExpiryDate(this.vehicleDriverNatIdExpiryDate)
                .licenseExpiryDate(this.licenseExpiryDate)
                .nationalIdExpiryDate(this.nationalIdExpiryDate)
                .vehicleYearOfManufacture(this.yearOfManufacture)
                .build();
    }
}
