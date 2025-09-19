package com.twsila.common.entity.trip;

import com.twsila.common.entity.lookup.MaterialType;
import com.twsila.common.entity.lookup.PackingType;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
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
public class GoodsTrip extends Trip {

    @Column(name = "contains_packing", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsPacking;

    @Column(name = "contains_loading", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLoading;

    @Column(name = "contains_lift", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLift;

    @OneToOne
    private MaterialType materialType;

    @OneToOne
    private PackingType packingType;

    public GoodsTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setContainsLift(fullTripDto.getContainsLift());
        this.setContainsLoading(fullTripDto.getContainsLoading());
        this.setContainsPacking(fullTripDto.getContainsPacking());
        this.setPayloadWeight(fullTripDto.getPayloadWeight());
        this.setServiceType(ServiceType.GOODS);
    }
}
