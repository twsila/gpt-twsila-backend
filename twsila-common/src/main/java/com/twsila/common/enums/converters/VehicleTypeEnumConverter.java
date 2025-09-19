package com.twsila.common.enums.converters;

import com.twsila.common.enums.VehicleTypeEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class VehicleTypeEnumConverter implements AttributeConverter<VehicleTypeEnum,String> {
    @Override
    public String convertToDatabaseColumn(VehicleTypeEnum vehicleTypeEnum) {
        return vehicleTypeEnum.name();
    }

    @Override
    public VehicleTypeEnum convertToEntityAttribute(String s) {
        return Stream.of(VehicleTypeEnum.values()).filter(vehicleTypeEnum -> vehicleTypeEnum.name().equals(s)).findFirst().orElse(null);
    }
}
