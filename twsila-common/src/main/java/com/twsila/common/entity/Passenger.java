package com.twsila.common.entity;

import com.twsila.common.entity.lookup.SuspensionReason;
import com.twsila.common.enums.CountryCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long passengerId;

    @Column(name = "first_name", length = 25, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 25, nullable = false)
    private String lastName;

    @Column(length = 20, nullable = false)
    private String mobile;

    @Column(length = 75, nullable = false)
    private String email;

    private String gender;

    @Column(name = "date_of_birth")
    private String dateOfBirth;

    @Column(columnDefinition = "DOUBLE DEFAULT -1", nullable = false)
    private double rating;

    private boolean isDeleted;
    private boolean isDisabled; // Temporarily suspension
    private boolean isBlocked; // Permanent suspension

    @Column(nullable = false)
    private CountryCode countryCode;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "passenger_suspension_reasons",
            joinColumns = @JoinColumn(name = "passenger_id"),
            inverseJoinColumns = @JoinColumn(name = "suspension_reason_id")
    )
    private Set<SuspensionReason> suspensionReasons;

}
