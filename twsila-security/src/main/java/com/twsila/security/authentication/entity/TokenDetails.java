package com.twsila.security.authentication.entity;

import com.twsila.common.enums.UserType;
import com.twsila.common.entity.deviceentity.MobileUserDevice;
import com.twsila.common.entity.deviceentity.WebUserDevice;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Builder
public class TokenDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(length = 800)
    private String accessToken;

    @NotBlank
    @Column(length = 800)
    private String refreshToken;

    @ManyToOne
    @JoinColumn(name = "mobile_user_device_id")
    private MobileUserDevice mobileUserDevice;

    @ManyToOne
    @JoinColumn(name = "web_user_device_id")
    private WebUserDevice webUserDevice;

//    private String localIpAddress;
//
//    private String remoteIpAddress;
    private Long userId;
    @Column(nullable = false)
    private UserType userType;
    @Column(nullable = false)
    private String creationDate;
}
