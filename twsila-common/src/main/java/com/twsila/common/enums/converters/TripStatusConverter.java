package com.twsila.common.enums.converters;

import com.twsila.common.enums.TripStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class TripStatusConverter implements AttributeConverter<TripStatus,String> {
    @Override
    public String convertToDatabaseColumn(TripStatus tripStatus) {
        return tripStatus.name();
    }

    @Override
    public TripStatus convertToEntityAttribute(String s) {
        return Stream.of(TripStatus.values()).filter(tripStatus -> tripStatus.name().equals(s)).findFirst().orElse(null);
    }
}
