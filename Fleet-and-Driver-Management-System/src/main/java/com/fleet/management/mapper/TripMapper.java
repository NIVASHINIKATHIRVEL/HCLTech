
package com.fleet.management.mapper;


import com.fleet.management.dto.response.TripResponse;
import com.fleet.management.entity.Trip;

public final class TripMapper {

    private TripMapper() {
    }

    public static TripResponse toResponse(Trip trip) {

        return new TripResponse(
            trip.getTripId(),
            trip.getVehicle().getVehicleId(),
            trip.getVehicle().getRegistrationNumber(),
            trip.getDriver().getDriverId(),
            trip.getDriver().getFullName(),
            trip.getSourceLocation(),
            trip.getDestinationLocation(),
            trip.getScheduledStart(),
            trip.getActualStart(),
            trip.getActualEnd(),
            trip.getStartOdometer(),
            trip.getEndOdometer(),
            trip.getDistanceTravelled(),
            trip.getStatus(),
            trip.getCreatedAt(),
            trip.getUpdatedAt()
        );
    }
}
