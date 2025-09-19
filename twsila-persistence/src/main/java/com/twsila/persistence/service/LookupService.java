package com.twsila.persistence.service;

import com.twsila.common.config.CostCalculationsConfig;
import com.twsila.common.dto.CostCalculationsConfigDto;
import com.twsila.common.dto.LookupDto;

import com.twsila.common.entity.lookup.AllowedEndpoint;
import com.twsila.common.entity.lookup.IBaseLookup;
import com.twsila.common.entity.related_entity.CarManufacturer;
import com.twsila.common.entity.related_entity.CarModel;
import com.twsila.common.enums.UserType;
import com.twsila.common.entity.lookup.CountryLookup;
import com.twsila.persistence.repository.*;
import com.twsila.persistence.repository.lookup.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.*;

@Service
@RequiredArgsConstructor
public class LookupService {
    @Getter
    private Map<String, List<? extends IBaseLookup>> lookupData;
    private final AcceptanceTypeRepository acceptanceTypeRepository;
    private final ServiceTypeRepository serviceTypeRepository;
    private final NotificationTypeRepository notificationTypeRepository;
    private final RegistrationStatusRepository registrationStatusRepository;
    private final SubmitStatusRepository submitStatusRepository;
    private final ShippingTypeRepository shippingTypeRepository;
    private final TripStatusRepository tripStatusRepository;
    private final TankTypeRepository tankTypeRepository;
    private final TripModelTypeRepository tripModelTypeRepository;
    private final VehicleTypeRepository vehicleTypeRepository;
    private final PackingTypeRepository packingTypeRepository;
    private final MaterialTypeRepository materialTypeRepository;
    private final FrozenTypeRepository frozenTypeRepository;
    private final DriverStatusRepository driverStatusRepository;
    private final DriverAcquisitionLookupRepository driverAcquisitionLookupRepository;
    private final CountryLookupRepository countryLookupRepository;
    private final TankSizeRepository tankSizeRepository;
    private final RejectionReasonRepository rejectionReasonRepository;
    private final AllowedEndpointRepository allowedEndpointRepository;
    private final YearOfManufactureRepository yearOfManufactureRepository;
    private final CarModelRepository carModelRepository;
    private final CarManufacturerRepository carManufacturerRepository;

    private final CostCalculationsConfig costCalculationsConfig;

    @PostConstruct
    public void init() {
        lookupData = new HashMap<>();
        lookupData.put("AcceptanceType", acceptanceTypeRepository.findAll());
        lookupData.put("ServiceType", serviceTypeRepository.findAll());
        lookupData.put("NotificationType", notificationTypeRepository.findAll());
        lookupData.put("RegistrationStatus", registrationStatusRepository.findAll());
        lookupData.put("SubmitStatus", submitStatusRepository.findAll());
        lookupData.put("ShippingType", shippingTypeRepository.findAll());
        lookupData.put("TripStatus", tripStatusRepository.findAll());
        lookupData.put("TankType", tankTypeRepository.findAll());
        lookupData.put("TripModelType", tripModelTypeRepository.findAll());
        lookupData.put("VehicleType", vehicleTypeRepository.findAll());
        lookupData.put("PackingType", packingTypeRepository.findAll());
        lookupData.put("MaterialType", materialTypeRepository.findAll());
        lookupData.put("FrozenType", frozenTypeRepository.findAll());
        lookupData.put("DriverStatus", driverStatusRepository.findAll());
        lookupData.put("DriverAcquisition", driverAcquisitionLookupRepository.findAll());
        lookupData.put("TankSize", tankSizeRepository.findAll());
        lookupData.put("RejectionReason", rejectionReasonRepository.findAll());
        lookupData.put("YearOfManufacture", yearOfManufactureRepository.findAll());
    }

    public List<? extends IBaseLookup> getLookupByKey(LookupDto lookupDto) {
        return getLookupData().get(lookupDto.getLookupKey());
    }

    public List<CountryLookup> getCountryLookup() {
        String language = LocaleContextHolder.getLocale().getLanguage().equalsIgnoreCase("en") ? "en" : "ar";
        return countryLookupRepository.findAllByLanguage(language);
    }

    public List<AllowedEndpoint> getAllowedEndpoints(UserType userType) {
        return allowedEndpointRepository.findByUserTypeAndIsAllowedTrue(userType);
    }

    public List<CarModel> getCarModels() {
        return carModelRepository.findAllEnabled().stream().toList();
    }

    public List<CarManufacturer> getCarManufacturers(String vehicleCategory) {
        if(Objects.isNull(vehicleCategory)) {
            throw new RuntimeException("vc shouldn't be null");
        }else if(vehicleCategory.equalsIgnoreCase("bus")) {
            return carManufacturerRepository.findAllBusManufacturersAndShowInTwsilaIsTrue().stream().toList();
        }else if(vehicleCategory.equalsIgnoreCase("sedan")) {
            return carManufacturerRepository.findAllSedanManufacturersAndShowInTwsilaIsTrue().stream().toList();
        }
        throw new RuntimeException("vc should be either sedan or bus");
    }

    public CostCalculationsConfigDto getCostCalculationsConfig() {
        return new CostCalculationsConfigDto(
                costCalculationsConfig.getTwsilaCommissionForDriverAndBO(),
                costCalculationsConfig.getTwsilaCommissionForPassenger(),
                costCalculationsConfig.getVatForDriverAndBo(),
                costCalculationsConfig.getVatForPassenger());
    }
}
