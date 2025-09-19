package com.twsila.driver.dto;


import com.twsila.common.entity.related_entity.*;
import com.twsila.common.entity.lookup.TankType;
import com.twsila.common.enums.CountryCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UpdateDriverDto {
    @NonNull
    private Long id;
    private String firstName;
    private String lastName;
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
    private Boolean canTransportFurniture;
    private Boolean canTransportGoods;
    private Boolean canTransportFrozen;
    private Boolean hasWaterTank;
    private Boolean hasOtherTanks;
    private Boolean hasPacking;
    private Boolean hasLoading;
    private Boolean hasAssembly;
    private Boolean hasLifting;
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
}
