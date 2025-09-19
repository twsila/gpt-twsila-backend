package com.twsila.common.enums;

public enum VehicleTypeEnum {
    SEDAN,
    BUS,
    TRUCK,
    SUV,
    HATCHBACK;
    public static VehicleTypeEnum fromString(String name) {
        for (VehicleTypeEnum type : VehicleTypeEnum.values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid vehicle type: " + name);
    }
}
