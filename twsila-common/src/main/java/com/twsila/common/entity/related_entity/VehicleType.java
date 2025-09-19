package com.twsila.common.entity.related_entity;

import com.twsila.common.entity.lookup.IBaseLookup;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.Set;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
public class VehicleType implements IBaseLookup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;

    @Column(name = "vehicle_type_ar", nullable = false)
    private String vehicleTypeAr;

    @NotNull
    private ServiceType serviceType;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinTable(
            name = "vehicle_n_of_passengers",
            joinColumns = { @JoinColumn(name = "vehicle_type_id") },
            inverseJoinColumns = { @JoinColumn(name = "number_of_passengers_id") }
    )
    private Set<NumberOfPassengers> numberOfPassengers;

//    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
//    @JoinTable(
//            name = "vehicle_type_truck_type",
//            joinColumns = { @JoinColumn(name = "vehicle_type_id") },
//            inverseJoinColumns = { @JoinColumn(name = "truck_type_id") }
//    )
//    private Set<VehicleShape> vehicleShapes;

    @OneToOne
    private Icon icon;

}
