package com.twsila.common.enums.converters;

import com.twsila.common.enums.SubmitStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class SubmitStatusConverter implements AttributeConverter<SubmitStatus,String> {
    @Override
    public String convertToDatabaseColumn(SubmitStatus submitStatus) {
        return submitStatus.name();
    }

    @Override
    public SubmitStatus convertToEntityAttribute(String s) {
        return Stream.of(SubmitStatus.values()).filter(submitStatus -> submitStatus.name().equals(s)).findFirst().orElse(null);
    }
}
