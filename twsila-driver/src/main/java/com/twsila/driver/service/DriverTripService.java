package com.twsila.driver.service;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.constant.PassengerAppNotificationBody;
import com.twsila.common.constant.PassengerAppNotificationTitle;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralUserException;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.persistence.service.NotificationService;
import com.twsila.driver.dto.BasicTripWithTripStatusDto;
import com.twsila.driver.dto.DriverRatingDto;
import com.twsila.common.entity.Driver;
import com.twsila.persistence.repository.DriverRepository;
import com.twsila.persistence.repository.TripRepository;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.CancelledByEnum;
import com.twsila.common.enums.TripStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class DriverTripService {

    private final TripRepository tripRepository;
    private final DriverRepository driverRepository;
    private final NotificationService notificationService;

    public TripStatus changeTripStatus(BasicTripWithTripStatusDto basicTripWithTripStatusDto) throws FirebaseMessagingException {

        Optional<Trip> trip = tripRepository.findById(basicTripWithTripStatusDto.getTripId());
        if (trip.isPresent()) {
            trip.get().setTripStatus(basicTripWithTripStatusDto.getTripStatus());

            if (basicTripWithTripStatusDto.getTripStatus() == TripStatus.TRIP_COMPLETED) {
                trip.get().setCompletionDate(String.valueOf(System.currentTimeMillis()));
            }

            tripRepository.save(trip.get());
            notificationService.sendNotificationToPassengerApp(
                    Collections.singleton(trip.get().getPassenger().getPassengerId()),
                    PassengerAppNotificationTitle.TRIP_STATUS,
                    PassengerAppNotificationBody.TRIP_STATUS_CHANGED);
            return basicTripWithTripStatusDto.getTripStatus();
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.TRIP_NOT_FOUND);
        }
    }

    public double rateDriverFromPassenger(DriverRatingDto driverRatingDto) {
        Optional<Driver> driver = driverRepository.findById(driverRatingDto.getUserId());
        Optional<Trip> trip = tripRepository.findById(driverRatingDto.getTripId());
        if (driver.isPresent() && trip.isPresent()) {
            double rate = driver.get().getRating();
            driver.get().setRating(rate == -1 ? (double) driverRatingDto.getRating() : ((double) driverRatingDto.getRating() + rate) / 2.0);
            driverRepository.save(driver.get());

            trip.get().setDriverRating(driverRatingDto.getRating());
            tripRepository.save(trip.get());

            return driverRatingDto.getRating();
        } else {
            log.error("Trip or Driver may be not found");
            throw new GeneralUserException(TwsilaErrorCodes.USER_NOT_EXIST);
        }
    }

    public Trip cancelTrip(Long tripId) {
        Optional<Trip> trip = tripRepository.findById(tripId);
        if (trip.isPresent()) {
            trip.get().setTripStatus(TripStatus.TRIP_CANCELLED);
            trip.get().setCancelledByEnum(CancelledByEnum.DRIVER);
            tripRepository.save(trip.get());
            return trip.get();
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.TRIP_NOT_FOUND);
        }
    }
}
