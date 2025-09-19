package com.twsila.common.entity;

import com.twsila.common.entity.lookup.RegistrationStatus;
import com.twsila.common.entity.lookup.RejectionReason;
import com.twsila.common.entity.lookup.SuspensionReason;
import com.twsila.common.entity.lookup.TankType;
import com.twsila.common.entity.related_entity.*;
import com.twsila.common.enums.CountryCode;
import com.twsila.common.enums.DriverStatusEnum;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.*;
import lombok.*;

import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 25, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 25, nullable = false)
    private String lastName;

    @Column(length = 20, nullable = false, unique = true)
    private String mobile;

    @Column(length = 75, nullable = false)
    private String email;

    private String gender;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @NotNull
    @ElementCollection
    private List<ServiceType> serviceTypes = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "registration_status_id", columnDefinition = "BIGINT DEFAULT 1", nullable = false)
    private RegistrationStatus registrationStatus;

    @NotNull
    private DriverStatusEnum driverStatus = DriverStatusEnum.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "vehicle_type_id")
    private VehicleType vehicleType;

    @ManyToOne
    @JoinColumn(name = "truck_type_id")
    private TruckType truckType;

    @ManyToOne
    @JoinColumn(name = "number_of_passengers_id")
    private NumberOfPassengers numberOfPassengers;

    @ManyToOne
    @JoinColumn(name = "car_manufacturer_id")
    private CarManufacturer carManufacturer;

    @ManyToOne
    @JoinColumn(name = "car_model_id")
    private CarModel carModel;

    @Column(name = "can_transport_furniture", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean canTransportFurniture;

    @Column(name = "can_transport_goods", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean canTransportGoods;

    @Column(name = "can_transport_frozen", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean canTransportFrozen;

    @Column(name = "has_water_tank", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasWaterTank;

    @Column(name = "has_other_tanks", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasOtherTanks;

    @Column(name = "has_packing", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasPacking;

    @Column(name = "has_loading", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasLoading;

    @Column(name = "has_Assembly", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasAssembly;

    @Column(name = "has_lifting", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean hasLifting;

    @Column(name = "plate_number", nullable = false)
    private String plateNumber;

    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DriverImage> images = new ArrayList<>();

    @Column(name = "is_acknowledged", columnDefinition = "BOOLEAN DEFAULT false", nullable = false)
    private boolean isAcknowledged;

    @Column(columnDefinition = "DOUBLE DEFAULT -1", nullable = false)
    private double rating;

    private boolean isDeleted;
    private boolean isDisabled; // Temporarily suspension
    private boolean isBlocked; // Permanent suspension

    private Long businessOwnerId;

    @Column(nullable = false)
    private CountryCode countryCode;

    @Column(name = "national_id", length = 40, nullable = false)
    private String nationalId;

    @ManyToOne
    @JoinColumn(name = "tank_type_id")
    private TankType tankType;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "driver_rejection_reasons",
            joinColumns = @JoinColumn(name = "driver_id"),
            inverseJoinColumns = @JoinColumn(name = "rejection_reason_id")
    )
    private Set<RejectionReason> rejectionReasons;

    @Column(nullable = false)
    private String vehicleDocExpiryDate;

    @Column(nullable = false)
    private String vehicleOwnerNatIdExpiryDate;

    @Column(nullable = false)
    private String vehicleDriverNatIdExpiryDate;

    @Column(nullable = false)
    private String licenseExpiryDate;

    @Column(nullable = false)
    private boolean proceedFirstTimeApproval;

    @Column(name = "nat_id_expiry_date", nullable = false)
    private String nationalIdExpiryDate;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "driver_suspension_reasons",
            joinColumns = @JoinColumn(name = "driver_id"),
            inverseJoinColumns = @JoinColumn(name = "suspension_reason_id")
    )
    private Set<SuspensionReason> suspensionReasons;
    private String vehicleYearOfManufacture;
}
