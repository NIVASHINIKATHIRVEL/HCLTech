
package com.fleet.management.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CompleteTripRequest(

    @NotNull(message = "Ending odometer is required")
    @PositiveOrZero(message = "Ending odometer cannot be negative")
    Long endOdometer

) {}
