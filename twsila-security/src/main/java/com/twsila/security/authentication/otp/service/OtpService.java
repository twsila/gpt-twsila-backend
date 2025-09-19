package com.twsila.security.authentication.otp.service;

import com.twsila.common.exception_handler.errorMessage.TwsilaErrorCodes;
import com.twsila.common.exception_handler.exception.GeneralValidationException;
import com.twsila.security.authentication.otp.utils.OtpDto;
import com.twsila.security.authentication.otp.utils.OtpGenerator;
import com.twsila.security.authentication.otp.repository.OtpRepository;
import com.twsila.security.authentication.otp.entity.Otp;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OtpService {
    private final OtpRepository otpRepository;
    private final SmsService smsService;
    private final long OTP_LIVE_TIME_IN_MINUTES = 5;

    public Otp generateOtp(OtpDto otpDto) {
        String generatedOtp = OtpGenerator.generateOtp();
        String msg = "Your OTP is " + generatedOtp + " " + otpDto.getAppSignature();
        Timestamp timestamp = new Timestamp(new Date().getTime());
        smsService.sendSms(otpDto.getMobile(), msg);

        Otp otp = Otp.builder()
                .otp(generatedOtp)
                .message(msg)
                .mobile(otpDto.getMobile())
                .createdAt(timestamp)
                .build();
        otpRepository.save(otp);
        return otp;
    }

    public ResponseEntity<?> resendOtp(OtpDto otpDto) {
        Optional<Otp> otp = otpRepository.findLatestByMobile(otpDto.getMobile());
        if (otp.isPresent()) {
            Timestamp now = new Timestamp(new Date().getTime());
            if ((now.getTime() - otp.get().getCreatedAt().getTime()) < OTP_LIVE_TIME_IN_MINUTES * 1000 * 60) {
                smsService.sendSms(otpDto.getMobile(), otp.get().getMessage());
                return new ResponseEntity<>(otp, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("OTP expired", HttpStatus.BAD_REQUEST);
            }

        } else {
            return new ResponseEntity<>(generateOtp(otpDto), HttpStatus.OK);
        }
    }

    public ResponseEntity<String> validateOtp(OtpDto otpDto) {
        Optional<Otp> otp = otpRepository.findLatestByMobile(otpDto.getMobile());
        if (otp.isPresent()) {
            // String generatedOtp = otp.get().getOtp();
            Timestamp now = new Timestamp(new Date().getTime());

            if (otpDto.getUserOtp().equals(otpDto.getGeneratedOtp())) {
                if ((now.getTime() - otp.get().getCreatedAt().getTime()) < OTP_LIVE_TIME_IN_MINUTES * 1000 * 60) {
                    return new ResponseEntity<>("OTP validated successfully", HttpStatus.OK);
                } else {
                    throw new GeneralValidationException("OTP expired");
                }
            } else {
                throw new GeneralValidationException(TwsilaErrorCodes.OTP_NOT_VALID);
            }
        } else {
            throw new GeneralValidationException(TwsilaErrorCodes.RECORD_NOT_FOUND);
        }
    }
}
