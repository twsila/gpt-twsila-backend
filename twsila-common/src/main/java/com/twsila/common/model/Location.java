package com.twsila.common.model;

import jakarta.persistence.Embeddable;
import lombok.*;

import javax.validation.constraints.NotNull;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Data
public class Location {
    @NotNull
    private Double latitude;
    @NotNull
    private Double longitude;
    private String locationName;
    private String cityName="DefaultCityName";
}
