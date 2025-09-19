package com.twsila.common.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BusinessOwnerOfferDto {
    private Long businessOwnerId;
    private double newSuggestedOffer;
    private Long tripId;
    private Long driverId;
}
