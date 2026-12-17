
package com.fleet.management.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record MaintenanceResponse(

    Long maintenanceId,

    Long vehicleId,

    String vehicleRegistrationNumber,

    String maintenanceType,

    String description,

    LocalDate serviceDate,

    Long odometerReading,

    BigDecimal cost,

    String serviceProvider,

    String status,

    LocalDate nextServiceDate,

    LocalDateTime createdAt,

    LocalDateTime updatedAt

) {}
