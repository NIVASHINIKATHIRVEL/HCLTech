
package com.fleet.management.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record StartTripRequest(

    @NotNull
    @PositiveOrZero
    Long startOdometer

) {}
