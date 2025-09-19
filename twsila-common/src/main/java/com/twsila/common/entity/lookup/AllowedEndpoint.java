package com.twsila.common.entity.lookup;

import com.twsila.common.enums.UserType;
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
public class AllowedEndpoint implements IBaseLookup {
    @Id
    private Long id;
    @NotBlank
    private String value;
    private boolean isAllowed;
    private UserType userType;
}
