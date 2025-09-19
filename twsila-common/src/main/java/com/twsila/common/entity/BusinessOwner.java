package com.twsila.common.entity;

import com.twsila.common.entity.lookup.RegistrationStatus;
import com.twsila.common.entity.lookup.RejectionReason;
import com.twsila.common.entity.lookup.SuspensionReason;
import com.twsila.common.entity.related_entity.BusinessOwnerImage;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
public class BusinessOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 25, nullable = false)
    private String firstName;

    @Column(name = "last_name", length = 25, nullable = false)
    private String lastName;

    @Column(name = "entity_name", length = 100, nullable = false)
    private String entityName;

    @Column(length = 20, nullable = false)
    private String mobile;

    @Column(length = 75, nullable = false)
    private String email;

    private String gender;

    @Column(name = "national_id", length = 40, nullable = false)
    private String nationalId;

    @Column(name = "nat_id_expiry_date", nullable = false)
    private String nationalIdExpiryDate;

    @Column(name="commercial_register_expiry_date", nullable = false)
    private String commercialRegisterExpiryDate;

    @Column(name = "tax_number", length = 40, nullable = false)
    private String taxNumber;

    @Column(name = "commercial_number", length = 40, nullable = false)
    private String commercialNumber;

    @OneToMany(mappedBy = "businessOwner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BusinessOwnerImage> images = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "registration_status_id")
    private RegistrationStatus registrationStatus;

    private boolean isDeleted;
    private boolean isDisabled; // Temporarily suspension
    private boolean isBlocked; // Permanent suspension

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "bo_rejection_reasons",
            joinColumns = @JoinColumn(name = "business_owner_id"),
            inverseJoinColumns = @JoinColumn(name = "rejection_reason_id")
    )
    private Set<RejectionReason> rejectionReasons;

    @Column(nullable = false)
    private boolean proceedFirstTimeApproval;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH})
    @JoinTable(
            name = "bo_suspension_reasons",
            joinColumns = @JoinColumn(name = "business_owner_id"),
            inverseJoinColumns = @JoinColumn(name = "suspension_reason_id")
    )
    private Set<SuspensionReason> suspensionReasons;
}
