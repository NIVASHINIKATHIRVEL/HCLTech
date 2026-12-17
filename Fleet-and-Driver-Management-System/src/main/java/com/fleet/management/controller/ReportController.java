
package com.fleet.management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.fleet.management.dto.response.*;
import com.fleet.management.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // 1. Overall trip summary
    @GetMapping("/trips/summary")
    public TripSummaryResponse getTripSummary() {

        return reportService.getTripSummary();
    }

    // 2. Vehicle utilization report
    @GetMapping("/vehicles/utilization")
    public List<VehicleUtilizationResponse> getVehicleUtilization() {

        return reportService.getVehicleUtilization();
    }

    // 3. Fuel expense report
    @GetMapping("/fuel-expenses")
    public List<FuelExpenseResponse> getFuelExpenses() {

        return reportService.getFuelExpenses();
    }

    // 4. Maintenance expense report
    @GetMapping("/maintenance-expenses")
    public List<MaintenanceExpenseResponse> getMaintenanceExpenses() {

        return reportService.getMaintenanceExpenses();
    }

    // 5. Driver performance report
    @GetMapping("/drivers/performance")
    public List<DriverPerformanceResponse> getDriverPerformance() {

        return reportService.getDriverPerformance();
    }

    // 6. Monthly expense report
    @GetMapping("/monthly-expenses")
    public List<MonthlyExpenseResponse> getMonthlyExpenses() {

        return reportService.getMonthlyExpenses();
    }
}
