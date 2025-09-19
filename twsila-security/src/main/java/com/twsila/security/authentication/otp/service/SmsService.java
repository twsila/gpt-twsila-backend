package com.twsila.security.authentication.otp.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.twsila.security.authentication.otp.utils.SMSRequestDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class SmsService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;

    @Value("${msegat.apiUrl}")
    private String apiUrl;

    @Value("${msegat.userName}")
    private String userName;

    @Value("${msegat.userSender}")
    private String userSender;

    @Value("${msegat.apiKey}")
    private String apiKey;


    public void sendSms(String mobileNumber, String message) {
        try {
            SMSRequestDTO smsRequest = new SMSRequestDTO(userName, mobileNumber, userSender, apiKey, message);
            String payload = objectMapper.writeValueAsString(smsRequest);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> entity = new HttpEntity<>(payload, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, entity, String.class);

            log.info("SMS send status: {}", response.getStatusCode());
            log.info("SMS send response: {}", response.getBody());
        } catch (Exception e) {
            log.error("Error sending SMS: {}", e.getMessage(), e);
        }
    }
}
