package com.twsila.driver.controller;

import com.twsila.common.dto.BasicMobileNumberDto;
import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.driver.dto.DriverDto;
import com.twsila.driver.dto.UpdateDriverDto;
import com.twsila.driver.service.DriverService;
import com.twsila.trip.service.TripService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {
    private final DriverService driverService;
    private final TripService tripService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse> registerDriver(@ModelAttribute DriverDto driverDTO) throws IOException {
        return new ResponseEntity<>(new SuccessResponse(driverService.register(driverDTO), TwsilaSuccessCodes.DRIVER_CREATED), HttpStatus.CREATED);
    }

    @PostMapping("/update-profile")
    public ResponseEntity<SuccessResponse> updateDriverProfile(@ModelAttribute UpdateDriverDto updateDriverDto) throws IOException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverService.validateAndPersist(driverService.updateProfile(updateDriverDto)),
                        TwsilaSuccessCodes.DRIVER_PROFILE_UPDATED), HttpStatus.OK);
    }

    @GetMapping(value = "/vehicle-types", produces = "application/json")
    public ResponseEntity<SuccessResponse> getVehicleTypesForPersonTransportation() {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverService.getVehicleTypes(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping(value = "/service-types", produces = "application/json")
    public ResponseEntity<SuccessResponse> getServiceTypes() {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverService.getServiceTypes(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @PostMapping("/trip-summary")
    public ResponseEntity<SuccessResponse> getTripSummary(@RequestBody BasicTripDto basicTripDTO) {
        Long userId = basicTripDTO.getUserId() != null? basicTripDTO.getUserId(): -1;
        return new ResponseEntity<>(
                new SuccessResponse(
                        tripService.findByIdOrElseThrow(userId, TwsilaErrorCodes.TRIP_NOT_FOUND),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }
    @PostMapping("/get-drivers")
    public ResponseEntity<SuccessResponse> getDrivers(@RequestBody BasicMobileNumberDto basicMobileNumberDto){
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverService.findAllByMobileLike(basicMobileNumberDto),
                        TwsilaSuccessCodes.DRIVER_SEARCH_RESULTS), HttpStatus.OK);
    }
}
