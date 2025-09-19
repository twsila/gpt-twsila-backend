package com.twsila.business_owner.controller;

import com.twsila.business_owner.dto.BusinessOwnerDto;
import com.twsila.business_owner.dto.UpdateBusinessOwnerDto;
import com.twsila.business_owner.service.BusinessOwnerService;
import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.common.model.SuccessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/bo")
@RequiredArgsConstructor
public class BusinessOwnerController {
    private final BusinessOwnerService businessOwnerService;

    @PostMapping("/register")
    public ResponseEntity<SuccessResponse> registerDriver(@ModelAttribute BusinessOwnerDto businessOwnerDTO) throws IOException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        businessOwnerService.register(businessOwnerDTO),
                        TwsilaSuccessCodes.BUSINESS_OWNER_CREATED), HttpStatus.CREATED);
    }

    @PostMapping("/update-profile")
    private ResponseEntity<SuccessResponse> updateBusinessEntityProfile(@ModelAttribute UpdateBusinessOwnerDto updateBusinessOwnerDto) throws IOException {
        return new ResponseEntity<>(
                new SuccessResponse(
                        businessOwnerService.validateAndPersist(businessOwnerService.businessOwnerUpdateProfile(updateBusinessOwnerDto)),
                        TwsilaSuccessCodes.BUSINESS_OWNER_PROFILE_UPDATED), HttpStatus.OK);
    }
}
