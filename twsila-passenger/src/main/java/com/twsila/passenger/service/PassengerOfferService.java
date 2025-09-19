package com.twsila.passenger.service;

import com.twsila.common.constant.DriverAppNotificationBody;
import com.twsila.common.constant.DriverAppNotificationTitle;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.SelectTripRequestDto;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.offer.AcceptedOffer;
import com.twsila.common.entity.offer.Offer;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.AcceptanceType;
import com.twsila.common.enums.TripModelType;
import com.twsila.common.enums.TripStatus;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.persistence.service.NotificationService;
import com.twsila.persistence.repository.AcceptedOfferRepository;
import com.twsila.persistence.repository.OfferRepository;
import com.twsila.persistence.repository.TripRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PassengerOfferService {
    private final OfferRepository offerRepository;
    private final AcceptedOfferRepository acceptedOfferRepository;
    private final TripRepository tripRepository;
    private final NotificationService notificationService;

    public List<Driver> getOffers(Long tripId) {
        return offerRepository.findAllByTripId(tripId);
    }

    public Offer acceptOffer(BasicTripDto basicTripDto) throws Exception {
        Offer offer = offerRepository.findById(basicTripDto.getOfferId()).orElseThrow(
                () -> new GeneralValidationException(TwsilaErrorCodes.RECORD_NOT_FOUND));

        offer.setAcceptanceStatus(AcceptanceType.ACCEPTED);
        offer.getTrip().setTripStatus(TripStatus.WAITING_FOR_PAYMENT);
        offerRepository.save(offer);
        Trip trip = offer.getTrip();
        populateAcceptedOffer(trip, offer);
        notificationService.sendNotificationToDriverApp(
                Collections.singleton(offer.getDriver().getId()),
                DriverAppNotificationTitle.OFFER_ACCEPTED,
                DriverAppNotificationBody.OFFER_ACCEPTED);
        return offer;
    }
    private void populateAcceptedOffer(Trip trip, Offer offer) {
        AcceptedOffer acceptedOffer = AcceptedOffer.builder()
                .trip(trip)
                .offer(offer)
                .build();
        acceptedOfferRepository.save(acceptedOffer);
        trip.setAcceptedOffer(acceptedOffer);
        tripRepository.save(trip);
    }
    public List<Trip> passengerSelectMyTrips(SelectTripRequestDto selectTripRequestDto) {
        TripModelType tripModelType = selectTripRequestDto.getTripModelType();
        return switch (tripModelType) {
            case SCHEDULED_TODAY_TRIPS -> getScheduledTrips(selectTripRequestDto.getUserId());
            case OLD_TRIPS -> tripRepository.findOldTripsByPassengerId(selectTripRequestDto.getUserId());
            default -> null;
        };
    }
    public List<Trip> getScheduledTrips(Long userId){
        return tripRepository.findScheduledTripsByPassengerId(userId);
    }
}
