package com.twsila.common.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class CostCalculationsConfigDto {
    private Double twsilaCommissionForDriverAndBO;
    private Double twsilaCommissionForPassenger;
    private Double vatForDriverAndBo;
    private Double vatForPassenger;
}
