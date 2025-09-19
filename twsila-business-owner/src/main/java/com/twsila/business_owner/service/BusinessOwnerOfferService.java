package com.twsila.business_owner.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.constant.DriverAppNotificationBody;
import com.twsila.common.constant.DriverAppNotificationTitle;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.BusinessOwnerOfferDto;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.persistence.repository.*;
import com.twsila.persistence.service.NotificationService;
import com.twsila.common.entity.BusinessOwner;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.offer.AcceptedOffer;
import com.twsila.common.entity.offer.Offer;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.AcceptanceType;
import com.twsila.common.enums.TripStatus;
import com.twsila.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class BusinessOwnerOfferService {
    private final OfferRepository offerRepository;
    private final DriverRepository driverRepository;
    private final TripService tripService;
    private final TripRepository tripRepository;
    private final AcceptedOfferRepository acceptedOfferRepository;
    private final BusinessOwnerRepository businessOwnerRepository;
    private final NotificationService notificationService;

    public Object acceptOffer(BusinessOwnerOfferDto businessOwnerOfferDto) throws FirebaseMessagingException {
        Optional<BusinessOwner> businessOwner = businessOwnerRepository.findById(businessOwnerOfferDto.getBusinessOwnerId());
        if (businessOwner.isPresent()) {
            Trip trip = tripService.findByIdOrElseThrow(businessOwnerOfferDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
            Driver driver = findDriverById(businessOwnerOfferDto.getDriverId());
            Offer offer = Offer.builder()
                    .trip(trip).businessOwnerId(businessOwner.get().getId())
                    .driverOffer(trip.getClientOffer())
                    .driver(driver)
                    .acceptanceStatus(AcceptanceType.ACCEPTED)
                    .build();
            offer = offerRepository.save(offer);
            trip.getOffers().add(offer);
            tripRepository.save(trip);
            //populateAcceptedOffer(trip, offer);
            notificationService.sendNotificationToDriverApp(
                    Collections.singleton(driver.getId()),
                    DriverAppNotificationTitle.OFFER_ACCEPTED,
                    DriverAppNotificationBody.OFFER_ACCEPTED);
        } else {
            throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
        }
        return null;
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

    public void assignDriver(BasicTripDto basicTripDto) {
        Trip trip = tripService.findByIdOrElseThrow(basicTripDto.getTripId(), TwsilaErrorCodes.TRIP_NOT_FOUND);
        trip.setTripStatus(TripStatus.WAITING_FOR_PAYMENT);
        if (offerRepository.findByBusinessAndTripId(basicTripDto.getBusinessOwnerId(), trip.getId()).isPresent()) {
            Driver driver = findDriverById(basicTripDto.getUserId());
            Offer offer = offerRepository.findByBusinessAndTripId(basicTripDto.getBusinessOwnerId(), trip.getId()).get();
            offer.setDriver(driver);
            offer.setAcceptanceStatus(AcceptanceType.PROPOSED);
            offer = offerRepository.save(offer);
            trip.getOffers().add(offer);
            tripRepository.save(trip);
        }
    }

    public Driver findDriverById(Long id) {
        Optional<Driver> driver = driverRepository.findDriverById(id);
        if (driver.isPresent()) {
            return driver.get();
        }
        throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
    }
}
