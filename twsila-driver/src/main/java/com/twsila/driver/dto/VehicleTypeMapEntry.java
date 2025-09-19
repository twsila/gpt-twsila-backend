package com.twsila.driver.dto;

import com.twsila.common.entity.related_entity.Icon;
import com.twsila.common.entity.related_entity.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class VehicleTypeMapEntry {
    private List<VehicleType> vehicleTypes;
    private Icon serviceIcon;
    private String serviceName;
    private String serviceNameAr;
}
