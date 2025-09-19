package com.twsila.common.enums.converters;

import com.twsila.common.enums.CountryCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class CountryCodeConverter implements AttributeConverter<CountryCode, String> {
    @Override
    public String convertToDatabaseColumn(CountryCode countryCode) {
        return countryCode.name();
    }

    @Override
    public CountryCode convertToEntityAttribute(String s) {
        return Stream.of(CountryCode.values()).filter(countryCode -> countryCode.name().equals(s)).findFirst().orElse(null);
    }
}
