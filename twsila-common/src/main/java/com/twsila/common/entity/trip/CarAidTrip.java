package com.twsila.common.entity.trip;

import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.IOException;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
@Entity
@PrimaryKeyJoinColumn(name = "id")
public class CarAidTrip extends Trip {

    public CarAidTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setServiceType(ServiceType.CAR_AID);
    }

}
