package com.twsila.common.dto;

import com.twsila.common.enums.CountryCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SelectTripPassengerDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String mobile;
    private double rating;
    private CountryCode countryCode;
}
