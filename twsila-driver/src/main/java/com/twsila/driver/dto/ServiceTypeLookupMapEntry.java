package com.twsila.driver.dto;

import com.twsila.common.entity.lookup.ServiceTypeLookup;
import com.twsila.common.entity.related_entity.Icon;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ServiceTypeLookupMapEntry {
    private List<ServiceTypeLookup> serviceTypeLookup;
    private Icon serviceIcon;
    private String serviceName;
    private String serviceNameAr;
}
