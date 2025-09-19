package com.twsila.persistence.service;

import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.*;
import com.twsila.common.enums.UserType;
import com.twsila.common.util.TwsilaUtils;
import com.twsila.persistence.service.devicehandling.MobileDeviceHandlingService;
import com.twsila.common.dto.NotificationDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    private final MobileDeviceHandlingService mobileDeviceHandlingService;

    public void sendNotificationToDriverApp(Set<Long> driverIds, String messageTitle, String messageBody) throws FirebaseMessagingException {
        Set<String> registrationIds = mobileDeviceHandlingService.findRegistrationIdByUserId(driverIds, UserType.DRIVER, false);
        NotificationDto notificationDto = NotificationDto.builder()
                .title(messageTitle)
                .body(messageBody)
                .tokens(registrationIds)
                .appName(TwsilaUtils.DRIVER_FIREBASE_APP_NAME)
                .build();
        sendNotification(notificationDto);
    }

    public void sendNotificationToPassengerApp(Set<Long> passengerIds, String messageTitle, String messageBody) throws FirebaseMessagingException {
        Set<String> registrationIds = mobileDeviceHandlingService.findRegistrationIdByUserId(passengerIds, UserType.PASSENGER, false);
        NotificationDto notificationDto = NotificationDto.builder()
                .title(messageTitle)
                .body(messageBody)
                .tokens(registrationIds)
                .appName(TwsilaUtils.PASSENGER_FIREBASE_APP_NAME)
                .build();
        sendNotification(notificationDto);
    }

    public List<String> sendNotification(NotificationDto notificationDto) throws FirebaseMessagingException {
        List<String> messages = new ArrayList<>();
        String appName = notificationDto.getAppName();
        FirebaseMessaging firebaseMessaging = FirebaseMessaging.getInstance(FirebaseApp.getInstance(appName));
        for (String token: notificationDto.getTokens()) {
            Message message = Message.builder()
                    .setToken(token)
                    .putData("title", notificationDto.getTitle())
                    .putData("body", notificationDto.getBody())
                    .setNotification(Notification.builder()
                    .setTitle(notificationDto.getTitle())
                    .setBody(notificationDto.getBody()).build())
                    .build();
            try {
                String ret = firebaseMessaging.send(message);
                messages.add(ret);
            } catch (FirebaseMessagingException e) {
                log.error("Error sending message to token: " + token, e);
            }
        }
        return messages;
    }
}
