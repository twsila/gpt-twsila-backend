package com.twsila.common.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.twsila.common.entity.Passenger;
import com.twsila.common.model.Location;
import com.twsila.common.enums.ServiceType;
import com.twsila.common.enums.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TripDto {
    private Long id;
    private String launchDate;
    private String pickupLocation;
    private String destination;
    private Passenger passenger;
    private String notes;
    private Double clientOffer;
    private List<MultipartFile> tripImages;
    private TripStatus tripStatus;
    private Double passengerRating;
    private Double driverRating;
    private Double tripRating;
    private ServiceType serviceType;

    @SneakyThrows
    public Location getPickupLocation() {
        return pickupLocation != null? new ObjectMapper().readValue(pickupLocation, Location.class):
                new Location(-200.0, -200.0, "", "");
    }
    @SneakyThrows
    public Location getDestination() {
        return destination != null? new ObjectMapper().readValue(destination, Location.class):
                new Location(-200.0, -200.0, "", "");
    }
}
