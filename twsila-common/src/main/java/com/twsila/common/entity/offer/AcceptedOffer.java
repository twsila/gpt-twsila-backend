package com.twsila.common.entity.offer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.twsila.common.entity.trip.Trip;
import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity
@Builder
public class AcceptedOffer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "offer_id", nullable = false)
    private Offer offer;
    @OneToOne
    @JoinColumn(name = "trip_id", nullable = false)
    @JsonIgnore
    private Trip trip;
}
