
package com.fleet.management.dto.response;

import java.math.BigDecimal;

public record FuelExpenseResponse(
    Long vehicleId,
    String registrationNumber,
    BigDecimal totalLitres,
    BigDecimal totalFuelCost
) {}
