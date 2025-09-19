package com.twsila.common.entity.trip;

import com.twsila.common.entity.lookup.TankType;
import com.twsila.common.dto.FullTripDto;
import com.twsila.common.enums.ServiceType;
import jakarta.persistence.*;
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
public class OtherTankTrip extends Trip {

    @ManyToOne
    @JoinColumn(name = "tank_type_id")
    private TankType tankType;

    public OtherTankTrip(FullTripDto fullTripDto) throws IOException {
        super(fullTripDto);
        this.setServiceType(ServiceType.OTHER_TANK);
        //this.setTankType(fullTripDto.getTankType());
    }
}
