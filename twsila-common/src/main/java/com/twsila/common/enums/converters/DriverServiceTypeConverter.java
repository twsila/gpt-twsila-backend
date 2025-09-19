package com.twsila.common.enums.converters;

import com.twsila.common.enums.ServiceType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class DriverServiceTypeConverter implements AttributeConverter<ServiceType,String> {
    @Override
    public String convertToDatabaseColumn(ServiceType serviceType) {
        return serviceType.name();
    }

    @Override
    public ServiceType convertToEntityAttribute(String s) {
        return Stream.of(ServiceType.values()).filter(driverServiceType -> driverServiceType.name().equals(s)).findFirst().orElse(null);
    }
}
