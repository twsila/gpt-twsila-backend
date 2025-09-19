package com.twsila.trip.mapper;

import com.twsila.common.dto.SelectTripPassengerDto;
import com.twsila.common.entity.Passenger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TripPassengerMapper {

    public SelectTripPassengerDto fromEntityToSelectTripPassengerDto(Passenger passenger) {
        return SelectTripPassengerDto.builder()
                .id(passenger.getPassengerId())
                .firstName(passenger.getFirstName())
                .lastName(passenger.getLastName())
                .mobile(passenger.getMobile())
                .rating(passenger.getRating())
                .countryCode(passenger.getCountryCode())
                .build();
    }
}
