package com.twsila.common.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TankTypeDto {
    private Long id;
    private String value;
    private String valueAr;
}
