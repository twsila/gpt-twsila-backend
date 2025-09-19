package com.twsila.common.entity.related_entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class CarManufacturer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String CarManufacturerEn;

    @Column(nullable = false)
    private String CarManufacturerAr;

    private Boolean showInTwsila;
    private Boolean produceBus;
    private Boolean produceSedan;
}
