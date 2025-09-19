package com.twsila.common.entity.trip;

import com.twsila.common.entity.related_entity.NumberOfPassengers;
import com.twsila.common.entity.related_entity.VehicleType;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.IOException;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@PrimaryKeyJoinColumn(name = "id")
public class PersonTrip extends Trip {
    @ManyToOne
    @JoinColumn(name = "number_of_passengers_id")
    private NumberOfPassengers numberOfPassengers;

    private boolean isWoman;

    @ManyToOne
    @JoinColumn(name = "vehicle_type_id", nullable = false)
    private VehicleType vehicleType;

    public PersonTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setServiceType(ServiceType.PERSONS);
        this.setNumberOfPassengers(fullTripDto.getNumberOfPassengers());
        this.setWoman(fullTripDto.getIsWoman());
        this.setVehicleType(fullTripDto.getVehicleType());
    }
}
