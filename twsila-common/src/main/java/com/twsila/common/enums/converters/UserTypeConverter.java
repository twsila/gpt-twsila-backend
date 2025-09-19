package com.twsila.common.enums.converters;

import com.twsila.common.enums.UserType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class UserTypeConverter implements AttributeConverter<UserType,String> {
    @Override
    public String convertToDatabaseColumn(UserType vehicleTypeEnum) {
        return vehicleTypeEnum.name();
    }

    @Override
    public UserType convertToEntityAttribute(String s) {
        return Stream.of(UserType.values()).filter(userType -> userType.name().equals(s)).findFirst().orElse(null);
    }
}
