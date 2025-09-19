package com.twsila.common.entity.trip;

import com.twsila.common.entity.lookup.FrozenType;
import com.twsila.common.entity.lookup.ShippingType;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.IOException;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@PrimaryKeyJoinColumn(name = "id")
public class FrozenTrip extends Trip {


    @Column(name = "contains_packing", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsPacking;

    @Column(name = "contains_loading", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLoading;

    @Column(name = "contains_lift", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLift;

    @Column(name = "contains_boxes",columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsBoxes;

    @ManyToOne
    @JoinColumn(name = "shipping_type_id")
    private ShippingType shippingType;

    @OneToOne
    private FrozenType frozenType;

    public FrozenTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setContainsLift(fullTripDto.getContainsLift());
        this.setContainsLoading(fullTripDto.getContainsLoading());
        this.setContainsPacking(fullTripDto.getContainsPacking());
        this.setPayloadWeight(fullTripDto.getPayloadWeight());
        this.setServiceType(ServiceType.FROZEN);
    }
}
