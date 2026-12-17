
package com.fleet.management.dto.response;

import java.math.BigDecimal;

public record MaintenanceExpenseResponse(
    Long vehicleId,
    String registrationNumber,
    Long totalServices,
    BigDecimal totalMaintenanceCost
) {}
