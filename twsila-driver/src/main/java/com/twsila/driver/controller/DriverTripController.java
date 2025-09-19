package com.twsila.driver.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.driver.dto.BasicTripWithTripStatusDto;
import com.twsila.driver.dto.DriverRatingDto;
import com.twsila.driver.service.DriverTripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/drivers/trips")
@RequiredArgsConstructor
public class DriverTripController {

    private final DriverTripService driverTripService;

    @PostMapping("/change-status")
    public ResponseEntity<SuccessResponse> changeTripStatus(@RequestBody BasicTripWithTripStatusDto basicTripWithTripStatusDto) throws FirebaseMessagingException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverTripService.changeTripStatus(basicTripWithTripStatusDto),
                        TwsilaSuccessCodes.CHANGE_TRIP_STATUS), HttpStatus.OK);
    }

    @PostMapping("/rate")
    public ResponseEntity<SuccessResponse> rateDriverFromPassenger(@RequestBody DriverRatingDto driverRatingDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverTripService.rateDriverFromPassenger(driverRatingDto),
                        TwsilaSuccessCodes.DRIVER_RATING), HttpStatus.OK);
    }
    @PostMapping("/cancel")
    public ResponseEntity<SuccessResponse> cancelTrip(@RequestBody BasicTripDto basicTripDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverTripService.cancelTrip(basicTripDto.getTripId()),
                        TwsilaSuccessCodes.TRIP_CANCELLED_BY_DRIVER), HttpStatus.OK);
    }
}
