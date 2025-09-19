/*
package com.twsila.common.enums.converters;

import com.twsila.common.enums.TripTimeType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class TripTimeTypeConverter implements AttributeConverter<TripTimeType,String> {
    @Override
    public String convertToDatabaseColumn(TripTimeType tripTimeType) {
        return tripTimeType.name();
    }

    @Override
    public TripTimeType convertToEntityAttribute(String s) {
        return Stream.of(TripTimeType.values()).filter(tripTimeType -> tripTimeType.name().equals(s)).findFirst().orElse(null);
    }
}
*/
