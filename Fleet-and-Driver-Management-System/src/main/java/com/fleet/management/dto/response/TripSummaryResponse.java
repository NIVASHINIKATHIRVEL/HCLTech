
package com.fleet.management.dto.response;

public record TripSummaryResponse(
    Long totalTrips,
    Long completedTrips,
    Long assignedTrips,
    Long inProgressTrips,
    Long cancelledTrips
) {}
