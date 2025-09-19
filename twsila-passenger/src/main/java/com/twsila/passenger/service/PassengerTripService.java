package com.twsila.passenger.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.constant.DriverAppNotificationBody;
import com.twsila.common.constant.DriverAppNotificationTitle;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.PassengerRatingDto;
import com.twsila.common.entity.Passenger;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.CancelledByEnum;
import com.twsila.common.enums.TripStatus;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.common.model.Location;
import com.twsila.persistence.service.NotificationService;
import com.twsila.passenger.dto.TripStatusDto;
import com.twsila.persistence.repository.PassengerRepository;
import com.twsila.persistence.repository.TripRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Objects;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class PassengerTripService {
    private final TripRepository tripRepository;
    private final PassengerRepository passengerRepository;
    private final NotificationService notificationService;

    public double ratePassengerFromDriver(PassengerRatingDto passengerRatingDto) {
        Optional<Passenger> passenger = passengerRepository.findById(passengerRatingDto.getUserId());
        Optional<Trip> trip = tripRepository.findById(passengerRatingDto.getTripId());
        if (passenger.isPresent() && trip.isPresent()) {
            double rate = passenger.get().getRating();
            passenger.get().setRating(rate == -1 ? (double) passengerRatingDto.getDriverRating() : ((double) passengerRatingDto.getDriverRating() + rate) / 2.0);
            passengerRepository.save(passenger.get());

            trip.get().setPassengerRating(passengerRatingDto.getDriverRating());
            trip.get().setTripRating(passengerRatingDto.getTripRating());
            tripRepository.save(trip.get());

            return passengerRatingDto.getDriverRating();
        } else {
            log.error("Trip or Passenger may be not found");
            throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
        }
    }

    public Trip cancelTrip(Long tripId) {
        Optional<Trip> trip = tripRepository.findById(tripId);
        if (trip.isPresent()) {
            trip.get().setTripStatus(TripStatus.TRIP_CANCELLED);
            trip.get().setCancelledByEnum(CancelledByEnum.PASSENGER);
            tripRepository.save(trip.get());
            return trip.get();
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.TRIP_NOT_FOUND);
        }
    }

    public Trip tripDetails(BasicTripDto basicTripDto) {
        Optional<Trip> trip = tripRepository.findById(basicTripDto.getTripId());
        if (trip.isPresent()) {
            return trip.get();
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.TRIP_NOT_FOUND);
        }
    }

    public Trip getDraftTrip(BasicTripDto basicTripDto) {
        Optional<Trip> trip = tripRepository.findDraftedTrip(basicTripDto.getUserId());
        if (trip.isPresent()) {
            trip.get().setPickupLocation(Objects.equals(trip.get().getPickupLocation(), new Location(-200.0, -200.0, "", "")) ? null : trip.get().getPickupLocation());
            trip.get().setDestination(Objects.equals(trip.get().getDestination(), new Location(-200.0, -200.0, "", "")) ? null : trip.get().getDestination());
            trip.get().setClientOffer(trip.get().getClientOffer() == 0 ? null : trip.get().getClientOffer());
            return trip.get();
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.TRIP_NOT_FOUND);
        }
    }

    public void changeTripStatus(TripStatusDto tripStatusDto) throws FirebaseMessagingException {
        Optional<Trip> trip = tripRepository.findById(tripStatusDto.getTripId());
        if (trip.isPresent()) {
            trip.get().setTripStatus(tripStatusDto.getTripStatus());
            tripRepository.save(trip.get());
            if (tripStatusDto.getTripStatus().equals(TripStatus.READY_FOR_TAKEOFF) && Objects.nonNull(trip.get().getAcceptedOffer())) {
                notificationService.sendNotificationToDriverApp(
                        Collections.singleton(trip.get().getAcceptedOffer().getOffer().getDriver().getId()),
                        DriverAppNotificationTitle.TRIP_STATUS_UPDATED,
                        DriverAppNotificationBody.TRIP_STATUS_UPDATED
                );
            }
            return;
        }
        throw new GeneralValidationException("Error Occurred");
    }
}
