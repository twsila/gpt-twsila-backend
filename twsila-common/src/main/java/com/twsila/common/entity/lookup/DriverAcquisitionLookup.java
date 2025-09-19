package com.twsila.common.entity.lookup;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DriverAcquisitionLookup implements IBaseLookup{
    @Id
    private Long id;

    @NotBlank
    private String value;

    @NotBlank
    private String valueAr;
}
