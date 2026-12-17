
package com.fleet.management.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TripRequest(

    @NotNull
    @Positive
    Long vehicleId,

    @NotNull
    @Positive
    Long driverId,

    @NotBlank
    String sourceLocation,

    @NotBlank
    String destinationLocation,

    @NotNull
    @FutureOrPresent
    LocalDateTime scheduledStart

) {}
