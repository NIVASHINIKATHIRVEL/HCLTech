
package com.fleet.management.dto.response;

public record DriverPerformanceResponse(
    Long driverId,
    String driverName,
    Long totalTrips,
    Long completedTrips,
    Long cancelledTrips
) {}
