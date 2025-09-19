package com.twsila.common.enums.converters;

import com.twsila.common.enums.AcceptanceType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class AcceptanceTypeConverter implements AttributeConverter<AcceptanceType,String> {
    @Override
    public String convertToDatabaseColumn(AcceptanceType acceptanceType) {
        return acceptanceType.name();
    }

    @Override
    public AcceptanceType convertToEntityAttribute(String s) {
        return Stream.of(AcceptanceType.values()).filter(acceptanceType -> acceptanceType.name().equals(s)).findFirst().orElse(null);
    }
}
