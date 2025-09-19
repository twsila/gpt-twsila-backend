package com.twsila.common.dto;

import com.twsila.common.enums.DriverAcquisitionEnum;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AcquisitionDto {
    private Long acquisitionId;
    private DriverAcquisitionEnum driverAcquisitionDecision;
}
