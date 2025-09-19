package com.twsila.business_owner.controller;

import com.google.firebase.messaging.FirebaseMessagingException;
import com.twsila.business_owner.service.BusinessOwnerOfferService;
import com.twsila.business_owner.service.DriverAcquisitionService;
import com.twsila.common.dto.*;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.driver.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver-acquisition")
@RequiredArgsConstructor
public class DriverAcquisitionController {
    private final DriverAcquisitionService driverAcquisitionService;
    private final DriverService driverService;
    private final BusinessOwnerOfferService businessOwnerOfferService;

    @PostMapping("/add-driver")
    public ResponseEntity<SuccessResponse> addDriver(@RequestBody DriverAcquisitionDto driverAcquisitionDto) throws FirebaseMessagingException {
        driverAcquisitionService.addDriverRequest(driverAcquisitionDto);
        return new ResponseEntity<>(
                new SuccessResponse(
                        null,
                        TwsilaSuccessCodes.ADD_DRIVER_TO_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/get-my-drivers")
    public ResponseEntity<SuccessResponse> getMyDrivers(@RequestBody DriverAcquisitionDto driverAcquisitionDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverService.findByBusinessOwnerId(driverAcquisitionDto.getBusinessOwnerId()),
                        TwsilaSuccessCodes.GET_REQUESTED_DRIVERS_BY_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/get-pending-drivers")
    public ResponseEntity<SuccessResponse> getPendingDrivers(@RequestBody DriverAcquisitionDto driverAcquisitionDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.findPendingDriversByBusinessOwner(driverAcquisitionDto.getBusinessOwnerId()),
                        TwsilaSuccessCodes.GET_REQUESTED_DRIVERS_BY_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/assign-driver")
    public ResponseEntity<SuccessResponse> assignDriver(@RequestBody AssignDriverDto assignDriverDto) throws Exception {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.assignDriverToTrip(assignDriverDto),
                        TwsilaSuccessCodes.GET_REQUESTED_DRIVERS_BY_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/propose-offer")
    public ResponseEntity<SuccessResponse> proposeOffer(@RequestBody BusinessOwnerOfferDto businessOwnerOfferDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.addBusinessOwnerOffer(businessOwnerOfferDto),
                        TwsilaSuccessCodes.GET_REQUESTED_DRIVERS_BY_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/accept-offer")
    public ResponseEntity<SuccessResponse> acceptOffer(@RequestBody BusinessOwnerOfferDto businessOwnerOfferDto) throws FirebaseMessagingException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        businessOwnerOfferService.acceptOffer(businessOwnerOfferDto),
                        TwsilaSuccessCodes.GET_REQUESTED_DRIVERS_BY_BUSINESS_OWNER), HttpStatus.OK);
    }

    @PostMapping("/select-trip")
    private ResponseEntity<SuccessResponse> selectTrip(@RequestBody SelectTripRequestDto selectTripRequestDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.selectTrip(selectTripRequestDto),
                        TwsilaSuccessCodes.SELECT_TRIP), HttpStatus.OK);
    }

    @PostMapping("/select-my-trip")
    private ResponseEntity<SuccessResponse> selectMyTrip(@RequestBody SelectTripRequestDto selectTripRequestDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.selectMyTrips(selectTripRequestDto),
                        TwsilaSuccessCodes.SELECT_MY_TRIP), HttpStatus.OK);
    }

    @GetMapping("/requests/{driverId}")
    private ResponseEntity<SuccessResponse> getAcquisitionRequestsForDriver(@PathVariable Long driverId) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        driverAcquisitionService.getAcquisitionRequestsForDriver(driverId),
                        TwsilaSuccessCodes.GET_BUSINESS_OWNER_ACQUISITION_REQUESTS), HttpStatus.OK);
    }

    @PostMapping("/driver-action")
    private ResponseEntity<SuccessResponse> takeActionOnAcquisitionRequestForDriver(@RequestBody AcquisitionDto acquisitionDto) {
        driverAcquisitionService.takeActionOnAcquisitionRequestForDriver(acquisitionDto);
        return new ResponseEntity<>(
                new SuccessResponse(
                        null,
                        TwsilaSuccessCodes.DRIVER_ACTION_TAKEN), HttpStatus.OK);
    }
}
