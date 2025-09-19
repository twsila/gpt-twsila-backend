package com.twsila.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class BasicTripDto {
    private Long userId;
    private Long offerId;
    private Long tripId;
    private Long businessOwnerId;
    private double driverOffer;
}
