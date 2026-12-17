
package com.fleet.management.dto.response;

import java.time.LocalDateTime;

import com.fleet.management.enums.TripStatus;

public record TripResponse(

    Long tripId,
    Long vehicleId,
    String vehicleRegistrationNumber,
    Long driverId,
    String driverName,
    String sourceLocation,
    String destinationLocation,
    LocalDateTime scheduledStart,
    LocalDateTime actualStart,
    LocalDateTime actualEnd,
    Long startOdometer,
    Long endOdometer,
    Long distanceTravelled,
    TripStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt

) {}
