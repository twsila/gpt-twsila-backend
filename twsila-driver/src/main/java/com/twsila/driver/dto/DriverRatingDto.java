package com.twsila.driver.dto;

import com.twsila.common.dto.BasicTripDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DriverRatingDto extends BasicTripDto {
    private Double rating;
}
