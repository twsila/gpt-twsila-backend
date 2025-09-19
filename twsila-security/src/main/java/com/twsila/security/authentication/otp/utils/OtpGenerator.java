package com.twsila.security.authentication.otp.utils;


import java.util.Random;

public class OtpGenerator {
    private static final int OTP_LENGTH = 6;

    public static String generateOtp() {
        Random random = new Random();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < OTP_LENGTH; i++) {
            builder.append(random.nextInt(10));
        }
        return builder.toString();
    }
}
