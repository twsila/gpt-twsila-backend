package com.twsila.trip.mapper;

import com.twsila.common.dto.SelectTripOfferDto;
import com.twsila.common.entity.offer.Offer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OfferMapper {

    public SelectTripOfferDto fromEntityToSelectTripOfferDto(Offer offer) {
        return SelectTripOfferDto.builder()
                .id(offer.getId())
                .driverId(offer.getDriver().getId())
                .businessOwnerId(offer.getBusinessOwnerId())
                .driverOffer(offer.getDriverOffer())
                .acceptanceStatus(offer.getAcceptanceStatus().toString())
                .creationDate(offer.getCreationDate())
                .build();
    }
}
