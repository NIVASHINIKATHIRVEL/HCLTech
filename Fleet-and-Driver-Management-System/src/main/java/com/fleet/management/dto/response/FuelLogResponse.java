
package com.fleet.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FuelLogResponse(

    Long fuelLogId,
    Long vehicleId,
    String vehicleRegistrationNumber,
    Long tripId,
    String fuelType,
    BigDecimal quantityLitres,
    BigDecimal pricePerLitre,
    BigDecimal totalCost,
    Long odometerReading,
    LocalDateTime fuelDate,
    String fuelStation,
    LocalDateTime createdAt

) {}
