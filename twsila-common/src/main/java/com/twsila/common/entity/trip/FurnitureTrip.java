package com.twsila.common.entity.trip;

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
public class FurnitureTrip extends Trip {

    @Column(name = "contains_packing", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsPacking;

    @Column(name = "contains_loading", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLoading;

    @Column(name = "contains_assemble", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsAssemble;

    @Column(name = "contains_lift", columnDefinition = "BOOLEAN DEFAULT false")
    private boolean containsLift;

    @Column(name = "furniture_items")
    private String furnitureItems;

    public FurnitureTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setServiceType(ServiceType.FURNITURE);
        this.setContainsLift(fullTripDto.getContainsLift());
        this.setContainsLoading(fullTripDto.getContainsLoading());
        this.setContainsPacking(fullTripDto.getContainsPacking());
        this.setContainsAssemble(fullTripDto.getContainsAssemble());
        this.setFurnitureItems(fullTripDto.getFurnitureItems());
    }
}
