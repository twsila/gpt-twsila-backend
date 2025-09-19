package com.twsila.common.dto;

import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.DriverAcquisition;
import com.twsila.common.enums.DriverAcquisitionEnum;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverAcquisitionDto {
    private Long businessOwnerId;
    private List<Long> driverIds;

    public DriverAcquisition fromDtoToEntity(Driver driver, BusinessOwner businessOwner){
        return DriverAcquisition.builder()
                .businessOwner(businessOwner)
                .driver(driver)
                .driverAcquisitionEnum(DriverAcquisitionEnum.PENDING)
                .creationDate(String.valueOf(System.currentTimeMillis()))
                .build();
    }
}
