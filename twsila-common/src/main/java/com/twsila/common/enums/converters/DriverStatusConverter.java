package com.twsila.common.enums.converters;

import com.twsila.common.enums.DriverStatusEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class DriverStatusConverter implements AttributeConverter<DriverStatusEnum,String> {
    @Override
    public String convertToDatabaseColumn(DriverStatusEnum driverStatusEnum) {
        return driverStatusEnum.name();
    }

    @Override
    public DriverStatusEnum convertToEntityAttribute(String s) {
        return Stream.of(DriverStatusEnum.values()).filter(driverStatusEnum -> driverStatusEnum.name().equals(s)).findFirst().orElse(null);
    }
}
