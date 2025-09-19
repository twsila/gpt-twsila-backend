package com.twsila.passenger.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.PassengerRatingDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.passenger.service.PassengerTripService;
import com.twsila.passenger.dto.TripStatusDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/passengers/trips")
@RequiredArgsConstructor
public class PassengerTripController {
    private final PassengerTripService passengerTripService;

    @PostMapping("/rate")
    public ResponseEntity<SuccessResponse> ratePassengerFromDriver(@RequestBody PassengerRatingDto passengerRatingDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerTripService.ratePassengerFromDriver(passengerRatingDto),
                        TwsilaSuccessCodes.PASSENGER_RATING), HttpStatus.OK);
    }
    @PostMapping("/cancel")
    public ResponseEntity<SuccessResponse> cancelPassenger(@RequestBody BasicTripDto basicTripDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerTripService.cancelTrip(basicTripDto.getTripId()),
                        TwsilaSuccessCodes.TRIP_CANCELLED_BY_PASSENGER), HttpStatus.OK);
    }

    @PostMapping("/details")
    public ResponseEntity<SuccessResponse> tripDetails(@RequestBody BasicTripDto basicTripDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerTripService.tripDetails(basicTripDto),
                        TwsilaSuccessCodes.PASSENGER_TRIP_DETAILS), HttpStatus.OK);
    }
    @PostMapping("/draft")
    public ResponseEntity<SuccessResponse> getDraftTrip(@RequestBody BasicTripDto basicTripDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerTripService.getDraftTrip(basicTripDto),
                        TwsilaSuccessCodes.PASSENGER_TRIP_DETAILS), HttpStatus.OK);
    }

    @PostMapping("/change-status")
    public ResponseEntity<SuccessResponse> changeTripStatusTmp(@RequestBody TripStatusDto tripStatusDto) throws FirebaseMessagingException {
        passengerTripService.changeTripStatus(tripStatusDto);
        return new ResponseEntity<>(
                new SuccessResponse(null,
                        TwsilaSuccessCodes.CHANGE_TRIP_STATUS), HttpStatus.OK);
    }
}
