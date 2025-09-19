package com.twsila.security.authentication.otp.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpDto {
    private String mobile;
    private String userOtp;
    private String generatedOtp;
    private String appSignature;
}
