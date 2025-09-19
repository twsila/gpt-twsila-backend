package com.twsila.common.enums;

import lombok.Getter;

@Getter
public enum TripStatus {
    DRAFTED,
    TRIP_SUBMITTED,
    TRIP_IN_NEGOTIATION,
    WAITING_FOR_PAYMENT,
    READY_FOR_TAKEOFF,
    HEADING_TO_PICKUP_POINT,
    ARRIVED_TO_PICKUP_POINT,
    HEADING_TO_DESTINATION,
    TRIP_COMPLETED,
    TRIP_CANCELLED
}
