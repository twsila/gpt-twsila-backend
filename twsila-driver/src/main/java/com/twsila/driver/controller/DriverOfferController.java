package com.twsila.driver.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.NotificationDto;
import com.twsila.common.dto.SelectTripRequestDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.driver.service.DriverOfferService;
import com.twsila.persistence.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/drivers/offers")
@RequiredArgsConstructor
@Slf4j
public class DriverOfferController {
    private final DriverOfferService driverOfferService;

    @PostMapping("/add")
    private ResponseEntity<SuccessResponse> addOffer(@RequestBody BasicTripDto basicTripDto) throws FirebaseMessagingException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverOfferService.addOffer(basicTripDto),
                        TwsilaSuccessCodes.ADD_OFFER), HttpStatus.CREATED);
    }

    @PutMapping("/accept")
    private ResponseEntity<SuccessResponse> acceptOffer(@RequestBody BasicTripDto basicTripDto) throws Exception {
        driverOfferService.acceptOffer(basicTripDto);
        return new ResponseEntity<>(
                new SuccessResponse(
                        null,
                        TwsilaSuccessCodes.ACCEPT_OFFER), HttpStatus.OK);
    }

    @PostMapping("/select-trip")
    private ResponseEntity<SuccessResponse> selectTrip(@RequestBody SelectTripRequestDto selectTripRequestDto) {
        log.info("in driver/offers/select-trip");
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverOfferService.selectTrip(selectTripRequestDto),
                        TwsilaSuccessCodes.SELECT_TRIP), HttpStatus.OK);
    }

    @PostMapping("/select-my-trip")
    private Object selectMyTrip(@RequestBody SelectTripRequestDto selectTripRequestDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverOfferService.selectMyTrips(selectTripRequestDto),
                        TwsilaSuccessCodes.SELECT_MY_TRIP), HttpStatus.OK);
    }
}
