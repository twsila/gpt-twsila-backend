package com.twsila.common.entity.trip;

import com.twsila.common.entity.Passenger;
import com.twsila.common.entity.offer.AcceptedOffer;
import com.twsila.common.entity.offer.Offer;
import com.twsila.common.entity.related_entity.TripImage;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.CancelledByEnum;
import com.twsila.common.model.Location;
import com.twsila.common.enums.ServiceType;
import com.twsila.common.enums.TripStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.twsila.common.util.TwsilaUtils.isValidTimestamp;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
@Inheritance(strategy = InheritanceType.JOINED)
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "latitude",
                    column = @Column(name = "pickup_latitude", updatable = false, nullable = false)),
            @AttributeOverride(name = "longitude",
                    column = @Column(name = "pickup_longitude", updatable = false, nullable = false)),
            @AttributeOverride(name = "locationName",
                    column = @Column(name = "pickup_locationName", updatable = false, nullable = false)),
            @AttributeOverride(name = "cityName",
                    column = @Column(name = "pickup_city_name", columnDefinition = "VARCHAR(255) DEFAULT 'DefaultCityName'"))
    })
    private Location pickupLocation;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "latitude",
                    column = @Column(name = "destination_latitude", updatable = false, nullable = false)),
            @AttributeOverride(name = "longitude",
                    column = @Column(name = "destination_longitude", updatable = false, nullable = false)),
            @AttributeOverride(name = "locationName",
                    column = @Column(name = "destination_locationName", updatable = false, nullable = false)),
            @AttributeOverride(name = "cityName",
                    column = @Column(name = "destination_city_name", columnDefinition = "VARCHAR(255) DEFAULT 'DefaultCityName'"))
    })
    private Location destination;

    @NotNull
    private TripStatus tripStatus;
    @NotNull
    private ServiceType serviceType;

    @Temporal(TemporalType.TIMESTAMP)
    private Date launchDate;

    private String launchDateTimestamp;

    private String tripNumber;

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    private String notes;

    @Column(name = "client_offer", length = 10, nullable = false)
    private Double clientOffer;
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TripImage> tripImages = new ArrayList<>();
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Offer> offers;
    @OneToOne
    @JoinColumn(name = "accepted_offer_id")
    private AcceptedOffer acceptedOffer;
    private String creationDate;
    private CancelledByEnum cancelledByEnum;


    private String completionDate;
    private Double passengerRating;
    private Double driverRating;
    private Double tripRating;
    @Column(name = "payload_weight", columnDefinition = "FLOAT DEFAULT 0.0")
    private float payloadWeight;

    protected Trip(FullTripDto fullTripDto) throws IOException {
        this.setId(fullTripDto.getId());
        this.setPickupLocation(fullTripDto.getPickupLocation());
        this.setDestination(fullTripDto.getDestination());
        this.setTripStatus(fullTripDto.getTripStatus());
        this.setLaunchDateTimestamp(fullTripDto.getLaunchDate());
        this.setLaunchDate(fullTripDto.getLaunchDate() != null && isValidTimestamp(fullTripDto.getLaunchDate()) ? new Date(Long.parseLong(fullTripDto.getLaunchDate())) : null);
        this.setPassenger(fullTripDto.getPassenger());
        this.setNotes(fullTripDto.getNotes());
        this.setClientOffer(fullTripDto.getClientOffer() != null ? fullTripDto.getClientOffer() : 0);
        this.setPassengerRating(fullTripDto.getPassengerRating() != null ? fullTripDto.getPassengerRating() : -1.0);
        this.setDriverRating(fullTripDto.getDriverRating() != null ? fullTripDto.getDriverRating() : -1.0);
        this.setTripRating(fullTripDto.getTripRating() != null ? fullTripDto.getTripRating() : -1.0);
        this.setCreationDate(String.valueOf(System.currentTimeMillis()));
    }
}
