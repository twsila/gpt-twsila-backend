package com.twsila.passenger.dto;

import com.twsila.common.enums.TripStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TripStatusDto {
    @NotNull
    private TripStatus tripStatus;
    @NotNull
    private Long tripId;
}
