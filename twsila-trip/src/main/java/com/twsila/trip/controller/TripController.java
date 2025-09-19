package com.twsila.trip.controller;

import com.twsila.common.dto.*;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/trips")
@RequiredArgsConstructor
public class TripController {
    private final TripService tripService;

    @PostMapping("/insert")
    private ResponseEntity<SuccessResponse> insertTrip(@ModelAttribute FullTripDto fullTripDto) throws IOException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        tripService.insertTrip(fullTripDto),
                        TwsilaSuccessCodes.INSERT_TRIP), HttpStatus.CREATED);
    }
    @PostMapping("/get-user-active-trips")
    private ResponseEntity<SuccessResponse> getActiveTrips(@RequestBody ActiveTripDto activeTripDto) throws IOException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        tripService.getTripByPassengerId(activeTripDto.getUserId()),
                        TwsilaSuccessCodes.GET_ACTIVE_TRIPS), HttpStatus.OK);
    }
}
