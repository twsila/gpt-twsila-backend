package com.twsila.driver.dto;

import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.enums.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class BasicTripWithTripStatusDto extends BasicTripDto {
    private TripStatus tripStatus;
}
