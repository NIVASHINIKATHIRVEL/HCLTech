
package com.fleet.management.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record VehicleRequest(

    @NotBlank
    @Size(max = 20)
    String registrationNumber,

    @NotBlank
    @Size(max = 40)
    String vehicleType,

    @NotBlank
    @Size(max = 60)
    String manufacturer,

    @NotBlank
    @Size(max = 60)
    String model,

    @NotNull
    @Min(1980)
    @Max(2100)
    Integer manufactureYear,

    @NotNull
    @DecimalMin("0.01")
    @Digits(integer = 8, fraction = 2)
    BigDecimal capacityKg,

    @NotNull
    @PositiveOrZero
    Long currentOdometer

) {}
