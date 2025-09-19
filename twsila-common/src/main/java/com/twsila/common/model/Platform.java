package com.twsila.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Platform {
    private List<String> registrationIdsList;
    private String platformName;
}

