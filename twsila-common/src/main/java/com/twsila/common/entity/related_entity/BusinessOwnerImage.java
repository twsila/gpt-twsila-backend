package com.twsila.common.entity.related_entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.twsila.common.entity.BusinessOwner;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
public class BusinessOwnerImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "business_owner_id")
    @JsonIgnore
    private BusinessOwner businessOwner;

    private String url;
}
