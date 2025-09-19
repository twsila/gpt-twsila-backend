package com.twsila.persistence.service;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import javax.annotation.PostConstruct;
import java.io.IOException;

@Configuration
@Slf4j
public class FCMInitializer {
    @Value("${app.driver-firebase-file-path}")
    private String DRIVER_APP_FIREBASE_CONFIG_PATH;

    @Value("${app.passenger-firebase-file-path}")
    private String PASSENGER_APP_FIREBASE_CONFIG_PATH;

    @PostConstruct
    public void initialize() {
        initializeFirebaseApp(DRIVER_APP_FIREBASE_CONFIG_PATH, "driverApp");
        initializeFirebaseApp(PASSENGER_APP_FIREBASE_CONFIG_PATH, "passengerApp");
    }

    private void initializeFirebaseApp(String configPath, String appName) {
        try {
            FirebaseOptions options = new FirebaseOptions.Builder()
                    .setCredentials(GoogleCredentials.fromStream(new ClassPathResource(configPath).getInputStream()))
                    .build();

            synchronized (this) {
                boolean isAppNotInitialized = FirebaseApp.getApps().stream()
                        .noneMatch(app -> app.getName().equals(appName));

                if (isAppNotInitialized) {
                    FirebaseApp.initializeApp(options, appName);
                    log.info("Firebase app initialized: {}", appName);
                }
            }
        } catch (IOException e) {
            log.error("Initialize Firebase app {} failed", appName, e);
            throw new RuntimeException(e);
        }
    }
}
