package com.twsila.common.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignDriverDto {
    private Long businessOwnerId;
    private Long driverId;
    private Long tripId;
}
