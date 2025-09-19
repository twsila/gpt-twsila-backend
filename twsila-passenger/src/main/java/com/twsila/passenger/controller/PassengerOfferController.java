package com.twsila.passenger.controller;


import com.twsila.common.dto.BasicTripDto;
import com.twsila.common.dto.SelectTripRequestDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.passenger.service.PassengerOfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/passengers/offers")
@RequiredArgsConstructor
public class PassengerOfferController {
    private final PassengerOfferService passengerOfferService;

    @PostMapping
    private ResponseEntity<SuccessResponse> getOffers(@RequestBody BasicTripDto basicTripDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerOfferService.getOffers(basicTripDto.getTripId()),
                        TwsilaSuccessCodes.GET_OFFERS), HttpStatus.OK);
    }

    @PutMapping("/accept")
    private ResponseEntity<SuccessResponse> acceptOffer(@RequestBody BasicTripDto basicTrip) throws Exception {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerOfferService.acceptOffer(basicTrip),
                        TwsilaSuccessCodes.ACCEPT_OFFER), HttpStatus.OK);
    }
    @PostMapping("/select-trip")
    public ResponseEntity<SuccessResponse> selectTrip(@RequestBody SelectTripRequestDto selectTripRequestDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        passengerOfferService.passengerSelectMyTrips(selectTripRequestDto),
                        TwsilaSuccessCodes.SELECT_TRIP), HttpStatus.OK);
    }
}
