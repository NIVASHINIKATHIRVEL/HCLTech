
package com.fleet.management.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.*;

public record FuelLogRequest(

    @NotNull(message = "Vehicle ID is required")
    @Positive(message = "Vehicle ID must be positive")
    Long vehicleId,

    @Positive(message = "Trip ID must be positive")
    Long tripId,

    @NotBlank(message = "Fuel type is required")
    @Pattern(
        regexp = "DIESEL|PETROL",
        message = "Fuel type must be DIESEL or PETROL"
    )
    String fuelType,

    @NotNull
    @DecimalMin(value = "0.01")
    @Digits(integer = 8, fraction = 2)
    BigDecimal quantityLitres,

    @NotNull
    @DecimalMin(value = "0.01")
    @Digits(integer = 8, fraction = 2)
    BigDecimal pricePerLitre,

    @NotNull
    @PositiveOrZero
    Long odometerReading,

    @NotNull
    @PastOrPresent(message = "Fuel date cannot be in the future")
    LocalDateTime fuelDate,

    @Size(max = 150)
    String fuelStation

) {}
