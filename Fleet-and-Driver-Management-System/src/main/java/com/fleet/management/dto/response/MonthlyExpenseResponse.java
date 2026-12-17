
package com.fleet.management.dto.response;

import java.math.BigDecimal;

public record MonthlyExpenseResponse(
    String month,
    BigDecimal fuelExpense,
    BigDecimal maintenanceExpense,
    BigDecimal totalExpense
) {}
