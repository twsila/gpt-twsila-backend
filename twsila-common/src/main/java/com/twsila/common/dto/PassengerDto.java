package com.twsila.common.dto;

import com.twsila.common.util.TwsilaUtils;
import com.twsila.common.entity.Passenger;
import com.twsila.common.enums.CountryCode;
import com.twsila.common.model.TwsilaBaseRequest;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PassengerDto extends TwsilaBaseRequest {
    private Long passengerId;
    private String firstName;
    private String lastName;
    private String mobile;
    @Email
    private String email;
    @Pattern(regexp = "^(M|F|)$")
    private String gender;
    private String dateOfBirth;
    private double rating;
    private CountryCode countryCode;

    public Passenger toEntity() {
        Passenger passenger = new Passenger();
        passenger.setEmail(this.getEmail());
        passenger.setGender(this.getGender());
        passenger.setLastName(this.getLastName());
        passenger.setFirstName(this.getFirstName());
        passenger.setDateOfBirth(this.getDateOfBirth() != null && TwsilaUtils.isValidTimestamp(this.getDateOfBirth()) ? this.getDateOfBirth() : null);
        passenger.setMobile(this.getMobile());
        passenger.setRating(-1);
        passenger.setCountryCode(this.countryCode);
        return passenger;
    }

    public Passenger fromDtoToEntityUpdate(Passenger passenger) {
        passenger.setEmail(this.getEmail());
        passenger.setGender(this.getGender());
        passenger.setLastName(this.getLastName());
        passenger.setFirstName(this.getFirstName());
        passenger.setDateOfBirth(this.getDateOfBirth() != null && TwsilaUtils.isValidTimestamp(this.getDateOfBirth()) ? this.getDateOfBirth() : null);        passenger.setMobile(this.getMobile());
        return passenger;
    }
}
