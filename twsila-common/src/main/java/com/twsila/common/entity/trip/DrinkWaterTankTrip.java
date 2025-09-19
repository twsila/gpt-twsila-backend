package com.twsila.common.entity.trip;

import com.twsila.common.entity.lookup.TankSize;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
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
public class DrinkWaterTankTrip extends Trip {

    @OneToOne
    private TankSize tankSize;
    public DrinkWaterTankTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setServiceType(ServiceType.DRINK_WATER_TANK);
    }

}
