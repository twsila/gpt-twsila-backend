//package com.twsila.common.enums.converters;
//
//import jakarta.persistence.Converter;
//
//import java.util.stream.Stream;
//
//@Converter(autoApply = true)
//public class RegistrationStatusConverter implements AttributeConverter<RegistrationStatus,String> {
//    @Override
//    public String convertToDatabaseColumn(RegistrationStatus registrationStatus) {
//        return registrationStatus.name();
//    }
//
//    @Override
//    public RegistrationStatus convertToEntityAttribute(String s) {
//        return Stream.of(RegistrationStatus.values()).filter(registrationStatus -> registrationStatus.name().equals(s)).findFirst().orElse(null);
//    }
//}
