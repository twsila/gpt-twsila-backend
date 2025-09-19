package com.twsila.common.enums.converters;

import com.twsila.common.enums.CancelledByEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class CancelledByConverter implements AttributeConverter<CancelledByEnum,String> {
    @Override
    public String convertToDatabaseColumn(CancelledByEnum cancelledByEnum) {
        if(cancelledByEnum!=null)
            return cancelledByEnum.name();
        return null;
    }

    @Override
    public CancelledByEnum convertToEntityAttribute(String s) {
        return Stream.of(CancelledByEnum.values()).filter(cancelledByEnum -> cancelledByEnum.name().equals(s)).findFirst().orElse(null);
    }
}
