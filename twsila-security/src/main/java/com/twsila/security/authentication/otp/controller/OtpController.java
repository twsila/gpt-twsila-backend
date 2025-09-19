package com.twsila.security.authentication.otp.controller;

import com.twsila.common.exception_handler.successHandling.TwsilaSuccessCodes;
import com.twsila.security.authentication.otp.service.OtpService;
import com.twsila.security.authentication.otp.utils.OtpDto;
import com.twsila.common.model.SuccessResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/otp")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;

    @PostMapping(value = "/generate", consumes = "application/json", produces = "application/json")
    public ResponseEntity<SuccessResponse> generateOtp(@RequestBody OtpDto otpDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        otpService.generateOtp(otpDto),
                        TwsilaSuccessCodes.OTP_GENERATED), HttpStatus.CREATED);
    }

    @PostMapping(value = "/validate", consumes = "application/json", produces = "application/json")
    public ResponseEntity<SuccessResponse> validateOtp(@RequestBody OtpDto otpDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        otpService.validateOtp(otpDto),
                        TwsilaSuccessCodes.OTP_VALIDATED), HttpStatus.OK);
    }

    @PostMapping(value = "/resend", consumes = "application/json", produces = "application/json")
    public ResponseEntity<SuccessResponse> resendOtp(@RequestBody OtpDto otpDto) {
        return new ResponseEntity<>(
                new SuccessResponse(
                        otpService.resendOtp(otpDto),
                        TwsilaSuccessCodes.OTP_RESENT), HttpStatus.OK);
    }
}