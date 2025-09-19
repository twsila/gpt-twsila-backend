package com.twsila.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DateFilter {
    private String startDate;
    private String endDate;
    private Boolean isToday;
}
