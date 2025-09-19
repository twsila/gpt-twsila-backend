package com.twsila.common.entity.deviceentity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class MobileUserDevice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="registration_id")
    private String registrationId;
    @Column(name = "device_os")
    private String deviceOs;
    @Column(name = "app_version")
    private String appVersion;

    @Column(name = "userId")
    private Long userId;

    @Column(nullable = false)
    private String userType;

}
