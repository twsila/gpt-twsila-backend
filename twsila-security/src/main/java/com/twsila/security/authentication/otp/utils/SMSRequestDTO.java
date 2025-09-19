package com.twsila.security.authentication.otp.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SMSRequestDTO {
    private String userName;
    private String numbers;
    private String userSender;
    private String apiKey;
    private String msg;
}
