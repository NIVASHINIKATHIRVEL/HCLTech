
package com.fleet.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fleet.management.enums.VehicleStatus;

public record VehicleResponse(
    Long vehicleId,
    String registrationNumber,
    String vehicleType,
    String manufacturer,
    String model,
    Integer manufactureYear,
    BigDecimal capacityKg,
    Long currentOdometer,
    VehicleStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
