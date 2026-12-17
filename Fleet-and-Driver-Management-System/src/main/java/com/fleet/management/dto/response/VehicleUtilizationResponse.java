
package com.fleet.management.dto.response;

import java.math.BigDecimal;

public record VehicleUtilizationResponse(
    Long vehicleId,
    String registrationNumber,
    Long totalTrips,
    Long totalDistance
) {}
