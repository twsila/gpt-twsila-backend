package com.twsila.common.enums.converters;

import com.twsila.common.exception_handler.ResponseType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class ResponseTypeConverter implements AttributeConverter<ResponseType, String> {
    @Override
    public String convertToDatabaseColumn(ResponseType responseType) {
        return responseType.name();
    }

    @Override
    public ResponseType convertToEntityAttribute(String s) {
        return Stream.of(ResponseType.values()).filter(responseType -> responseType.name().equals(s)).findFirst().orElse(null);
    }
}
