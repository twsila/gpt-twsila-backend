package com.twsila.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SelectTripOfferDto {
    private Long id;
    private Long driverId;
    private Long businessOwnerId;
    private Double driverOffer;
    private String acceptanceStatus;
    private String creationDate;
}
