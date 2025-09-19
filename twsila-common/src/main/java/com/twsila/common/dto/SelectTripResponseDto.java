package com.twsila.common.dto;

import com.twsila.common.entity.lookup.FrozenType;
import com.twsila.common.entity.lookup.MaterialType;
import com.twsila.common.entity.lookup.PackingType;
import com.twsila.common.entity.lookup.ShippingType;
import com.twsila.common.enums.CancelledByEnum;
import com.twsila.common.model.Location;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SelectTripResponseDto {
    private Long id;
    private Location pickupLocation;
    private Location destination;
    private String launchDate;
    private String tripStatus;
    private String serviceType;
    private String launchDateTimestamp;
    private String tripNumber;
    private SelectTripPassengerDto passenger;
    private String notes;
    private Double clientOffer;
    private List<String> tripImages;
    private List<SelectTripOfferDto> offers;
    private Double passengerRating;
    private Double driverRating;
    private Double tripRating;
    private String creationDate;
    private String completionDate;
    private CancelledByEnum cancelledByEnum;
    private float payloadWeight;
    private boolean containsPacking;
    private boolean containsLoading;
    private boolean containsLift;
    private boolean containsAssemble;
    private String furnitureItems;
    private boolean isWoman;
    private NumberOfPassengerDto numberOfPassengers;
    private VehicleTypeDto vehicleType;
    private TankTypeDto tankType;
    private TankSizeDto tankSize;
    private ShippingType shippingType;
    private FrozenType frozenType;
    private MaterialType materialType;
    private PackingType packingType;
}
