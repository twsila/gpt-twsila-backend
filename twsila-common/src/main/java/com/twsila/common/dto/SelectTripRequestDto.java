package com.twsila.common.dto;

import com.twsila.common.enums.SortCriterion;
import com.twsila.common.enums.TripModelType;
import com.twsila.common.model.DateFilter;
import com.twsila.common.model.Location;
import com.twsila.common.model.LocationFilter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SelectTripRequestDto {
    @NotNull
    private Long userId;
    @NotNull
    private TripModelType tripModelType;

    private DateFilter dateFilter;
    private LocationFilter locationFilter;
    private SortCriterion sortCriterion;
    private Location currentLocation;
    private String serviceTypesSelectedByBusinessOwner;
    private String serviceTypesSelectedByDriver;
}
