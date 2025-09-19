package com.twsila.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NumberOfPassengerDto {
    private Long id;
    private Integer numberOfPassengers;
}
