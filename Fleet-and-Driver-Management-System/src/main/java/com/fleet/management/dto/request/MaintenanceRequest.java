
package com.fleet.management.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.*;

public record MaintenanceRequest(

    @NotNull(message = "Vehicle ID is required")
    @Positive(message = "Vehicle ID must be positive")
    Long vehicleId,

    @NotBlank(message = "Maintenance type is required")
    @Size(max = 50)
    String maintenanceType,

    @Size(max = 500)
    String description,

    @NotNull(message = "Service date is required")
    @PastOrPresent(message = "Service date cannot be in the future")
    LocalDate serviceDate,

    @NotNull(message = "Odometer reading is required")
    @PositiveOrZero
    Long odometerReading,

    @NotNull(message = "Cost is required")
    @DecimalMin(value = "0.00")
    @Digits(integer = 10, fraction = 2)
    BigDecimal cost,

    @Size(max = 150)
    String serviceProvider,

    @NotBlank(message = "Status is required")
    @Pattern(
        regexp = "SCHEDULED|IN_PROGRESS|COMPLETED|CANCELLED",
        message = "Invalid maintenance status"
    )
    String status,

    @FutureOrPresent(message = "Next service date must be today or later")
    LocalDate nextServiceDate

) {}
