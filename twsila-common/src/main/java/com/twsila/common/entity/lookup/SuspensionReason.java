package com.twsila.common.entity.lookup;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SuspensionReason implements IBaseLookup {
    @Id
    private Long id;

    @NotBlank
    private String value;

    @NotBlank
    private String valueAr;

    @ManyToOne
    @JoinColumn(name = "suspension_type_id")
    private SuspensionType suspensionType;

    private boolean isPassenger;
    private boolean isDriver;
    private boolean isBo;
}
