package com.twsila.common.entity.lookup;

import com.twsila.common.entity.related_entity.Icon;
import com.twsila.common.entity.related_entity.TruckType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServiceTypeLookup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serviceType;
    private String serviceTypeAr;
    private String serviceTypeParam;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinTable(
            name = "service_type_lookup_truck_type",
            joinColumns = { @JoinColumn(name = "service_type_id") },
            inverseJoinColumns = { @JoinColumn(name = "truck_type_id") }
    )
    private List<TruckType> truckTypes;

    @OneToOne
    private Icon icon;
}
