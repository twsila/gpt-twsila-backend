package com.twsila.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PassengerRatingDto extends BasicTripDto {
    private Double driverRating;
    private Double tripRating;
}
