package com.twsila.common.enums.converters;

import com.twsila.common.enums.DriverAcquisitionEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class DriverAcquisitionConverter implements AttributeConverter<DriverAcquisitionEnum,String> {
    @Override
    public String convertToDatabaseColumn(DriverAcquisitionEnum driverAcquisitionEnum) {
        return driverAcquisitionEnum.name();
    }

    @Override
    public DriverAcquisitionEnum convertToEntityAttribute(String s) {
        return Stream.of(DriverAcquisitionEnum.values()).filter(driverAcquisitionEnum -> driverAcquisitionEnum.name().equals(s)).findFirst().orElse(null);
    }
}
