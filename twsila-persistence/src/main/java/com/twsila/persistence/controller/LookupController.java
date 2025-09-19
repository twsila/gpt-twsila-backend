package com.twsila.persistence.controller;

import com.twsila.common.dto.LookupDto;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import com.twsila.common.enums.UserType;
import com.twsila.persistence.service.LookupService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lookups")
@RequiredArgsConstructor
public class LookupController {

    private final LookupService lookupService;

    @GetMapping
    public ResponseEntity<SuccessResponse> getLookup() {
        lookupService.init();
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getLookupData(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @PostMapping("/by-key")
    public ResponseEntity<SuccessResponse> getLookupByKey(@RequestBody LookupDto lookupDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getLookupByKey(lookupDto),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping("/country")
    public ResponseEntity<SuccessResponse> getCountryLookups() {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getCountryLookup(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping("/allowed-endpoints")
    public ResponseEntity<SuccessResponse> getAllowedEndpoints(@NonNull @RequestParam("ut") String userType) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getAllowedEndpoints(UserType.valueOf(userType)),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping("/car-models")
    public ResponseEntity<SuccessResponse> getCarModels() {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getCarModels(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping("/car-manufacturers")
    public ResponseEntity<SuccessResponse> getCarManufacturers(@RequestParam("vc") String vehicleCategory) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getCarManufacturers(vehicleCategory),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }

    @GetMapping("/cost-calculations-config")
    public ResponseEntity<SuccessResponse> getCostCalculationsConfig() {
        return new ResponseEntity<>(
                new SuccessResponse(
                        lookupService.getCostCalculationsConfig(),
                        TwsilaSuccessCodes.LOOKUP_DATA_GENERATED), HttpStatus.OK);
    }
}
