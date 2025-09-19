package com.twsila.common.entity.offer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.twsila.common.entity.Driver;
import com.twsila.common.entity.trip.Trip;
import com.twsila.common.enums.AcceptanceType;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Builder
public class Offer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;
//    @ManyToOne
//    @JoinColumn(name = "business_owner_id")
    private Long businessOwnerId;//businessOwner;
    @ManyToOne
    @JoinColumn(name = "trip_id", nullable = false)
    @JsonIgnore
    private Trip trip;

//    @Column(unique = true, name = "driver_trip_unique_constraint", nullable = false)
//    private String driverTripUniqueConstraint;
//
//    @PrePersist
//    public void prePersist() {
//        if (driver != null) {
//            driverTripUniqueConstraint = driver.getId() + "-" + trip.getId();
//        } else {
//            driverTripUniqueConstraint = businessOwnerId + "-" + trip.getId();
//        }
//    }

    @Column(name = "driver_offer", nullable = false)
    private Double driverOffer;

    @Column(nullable = false)
    private AcceptanceType acceptanceStatus;
    private String creationDate;
}
