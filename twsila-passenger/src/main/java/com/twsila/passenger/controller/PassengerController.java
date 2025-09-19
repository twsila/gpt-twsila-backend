package com.twsila.passenger.controller;

import com.twsila.common.dto.PassengerDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.passenger.service.PassengerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/passengers")
@RequiredArgsConstructor
public class PassengerController {
    private final PassengerService passengerService;

    @PostMapping("/register")
    private ResponseEntity<SuccessResponse> passengerRegistration(@RequestBody PassengerDto passengerDTO) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerService.passengerRegistration(passengerDTO),
                        TwsilaSuccessCodes.PASSENGER_CREATED), HttpStatus.CREATED);
    }
    @PostMapping("/update-my-profile")
    private ResponseEntity<SuccessResponse> passengerUpdateProfile(@RequestBody PassengerDto passengerDTO) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerService.passengerUpdateProfile(passengerDTO),
                        TwsilaSuccessCodes.PASSENGER_PROFILE_UPDATED), HttpStatus.OK);
    }
}
