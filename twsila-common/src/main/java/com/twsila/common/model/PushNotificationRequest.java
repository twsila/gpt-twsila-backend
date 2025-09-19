package com.twsila.common.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class PushNotificationRequest {
    @JsonProperty("platforms")
    private List<Platform> platforms;
    private String topic;
    private String title;
    private String message;
}
