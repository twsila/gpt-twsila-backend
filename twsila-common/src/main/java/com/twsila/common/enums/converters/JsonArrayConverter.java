package com.twsila.common.enums.converters;

import jakarta.persistence.AttributeConverter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JsonArrayConverter implements AttributeConverter<List<Map<String, Object>>, String> {
  private final static ObjectMapper objectMapper = new ObjectMapper();

  @Override
  public String convertToDatabaseColumn(List<Map<String, Object>> attribute) {
    try {
      return objectMapper.writeValueAsString(attribute);
    } catch (Exception e) {
      throw new RuntimeException("Error converting JSON array to String", e);
    }
  }

  @Override
  public List<Map<String, Object>> convertToEntityAttribute(String dbData) {
    if (dbData == null) {
      return null;
    }
    try {
      return objectMapper.readValue(dbData, new TypeReference<>() {
      });
    } catch (IOException e) {
      throw new RuntimeException("Error converting String to JSON array", e);
    }
  }
}
