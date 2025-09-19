package com.twsila.common.dto;

import com.twsila.common.entity.related_entity.NumberOfPassengers;
import com.twsila.common.entity.related_entity.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FullTripDto extends TripDto {
    private Boolean containsLoading;
    private Boolean containsLift;
    private Boolean containsPacking;
    private float payloadWeight;
    private Long shippingType;
    private Integer frozenMaterial;
    private Boolean containsAssemble;
    private String furnitureItems;
    private Long packingType;
    private Long materialType;
    private Long frozenType;
    private Long tankSize;
    private Long tankType;
    private NumberOfPassengers numberOfPassengers;
    private Boolean isWoman;
    private VehicleType vehicleType;
}
