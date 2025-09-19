package com.twsila.common.entity.lookup;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "country_lookup")
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class CountryLookup {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long countryID;

    @Column(name = "country_name")
    private String countryName;
    @Column(name = "country_code")
    private String countryCode;
    @Column(name = "country_code_ar")
    private String countryCodeAr;
    @Column(name = "country")
    private String country;
    @Column(name = "image_url")
    private String imageURL;
    @Column(name = "language")
    private String language;
}