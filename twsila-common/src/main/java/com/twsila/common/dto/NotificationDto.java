package com.twsila.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class NotificationDto {
    private Set<String> tokens;
    @NotBlank
    private String body;
//    private String topic;
    @NotBlank
    private String title;
    private String userType;
    @NotNull
    private boolean toAllUsers;
    private boolean toAllPassengers;
    private boolean toAllDrivers;
    private boolean toAllBusinessOwners;
    @NotBlank
    private String appName;
}
