
package com.fleet.management.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleet.management.dto.response.*;
import com.fleet.management.repository.ReportRepository;

@Service
@Transactional(readOnly = true)
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    // 1. Trip summary
    public TripSummaryResponse getTripSummary() {

        Object[] result = (Object[]) reportRepository.getTripSummary();

        return new TripSummaryResponse(
            toLong(result[0]),
            toLong(result[1]),
            toLong(result[2]),
            toLong(result[3]),
            toLong(result[4])
        );
    }

    // 2. Vehicle utilization
    public List<VehicleUtilizationResponse> getVehicleUtilization() {

        return reportRepository.getVehicleUtilization()
            .stream()
            .map(row -> new VehicleUtilizationResponse(
                toLong(row[0]),
                (String) row[1],
                toLong(row[2]),
                toLong(row[3])
            ))
            .toList();
    }

    // 3. Fuel expenses
    public List<FuelExpenseResponse> getFuelExpenses() {

        return reportRepository.getFuelExpenses()
            .stream()
            .map(row -> new FuelExpenseResponse(
                toLong(row[0]),
                (String) row[1],
                toBigDecimal(row[2]),
                toBigDecimal(row[3])
            ))
            .toList();
    }

    // 4. Maintenance expenses
    public List<MaintenanceExpenseResponse> getMaintenanceExpenses() {

        return reportRepository.getMaintenanceExpenses()
            .stream()
            .map(row -> new MaintenanceExpenseResponse(
                toLong(row[0]),
                (String) row[1],
                toLong(row[2]),
                toBigDecimal(row[3])
            ))
            .toList();
    }

    // 5. Driver performance
    public List<DriverPerformanceResponse> getDriverPerformance() {

        return reportRepository.getDriverPerformance()
            .stream()
            .map(row -> new DriverPerformanceResponse(
                toLong(row[0]),
                (String) row[1],
                toLong(row[2]),
                toLong(row[3]),
                toLong(row[4])
            ))
            .toList();
    }

    // 6. Monthly expenses
    public List<MonthlyExpenseResponse> getMonthlyExpenses() {

        return reportRepository.getMonthlyExpenses()
            .stream()
            .map(row -> {

                BigDecimal fuel = toBigDecimal(row[1]);
                BigDecimal maintenance = toBigDecimal(row[2]);

                return new MonthlyExpenseResponse(
                    (String) row[0],
                    fuel,
                    maintenance,
                    toBigDecimal(row[3])
                );
            })
            .toList();
    }

    // Convert SQL numeric values into Long
    private Long toLong(Object value) {

        if (value == null) {
            return 0L;
        }

        return ((Number) value).longValue();
    }

    // Convert SQL numeric values into BigDecimal
    private BigDecimal toBigDecimal(Object value) {

        if (value == null) {
            return BigDecimal.ZERO;
        }

        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }

        return new BigDecimal(value.toString());
    }
}
