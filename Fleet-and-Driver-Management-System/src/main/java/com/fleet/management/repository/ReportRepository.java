
package com.fleet.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.fleet.management.entity.Trip;
import com.fleet.management.dto.response.*;

public interface ReportRepository extends JpaRepository<Trip, Long> {

    // 1. Overall trip summary
    @Query(value = """
        SELECT
            COUNT(*) AS totalTrips,
            COALESCE(SUM(CASE WHEN status = 'COMPLETED'
                THEN 1 ELSE 0 END), 0) AS completedTrips,
            COALESCE(SUM(CASE WHEN status = 'ASSIGNED'
                THEN 1 ELSE 0 END), 0) AS assignedTrips,
            COALESCE(SUM(CASE WHEN status = 'IN_PROGRESS'
                THEN 1 ELSE 0 END), 0) AS inProgressTrips,
            COALESCE(SUM(CASE WHEN status = 'CANCELLED'
                THEN 1 ELSE 0 END), 0) AS cancelledTrips
        FROM trip
        """, nativeQuery = true)
    Object getTripSummary();


    // 2. Vehicle utilization report
    @Query(value = """
        SELECT
            v.vehicle_id AS vehicleId,
            v.registration_number AS registrationNumber,
            COUNT(t.trip_id) AS totalTrips,
            COALESCE(SUM(
                CASE
                    WHEN t.status = 'COMPLETED'
                    THEN t.end_odometer - t.start_odometer
                    ELSE 0
                END
            ), 0) AS totalDistance
        FROM vehicle v
        LEFT JOIN trip t
            ON v.vehicle_id = t.vehicle_id
        GROUP BY v.vehicle_id, v.registration_number
        """, nativeQuery = true)
    List<Object[]> getVehicleUtilization();


    // 3. Fuel expense report
    @Query(value = """
        SELECT
            v.vehicle_id AS vehicleId,
            v.registration_number AS registrationNumber,
            COALESCE(SUM(f.quantity_litres), 0) AS totalLitres,
            COALESCE(SUM(f.total_cost), 0) AS totalFuelCost
        FROM vehicle v
        LEFT JOIN fuel_log f
            ON v.vehicle_id = f.vehicle_id
        GROUP BY v.vehicle_id, v.registration_number
        """, nativeQuery = true)
    List<Object[]> getFuelExpenses();


    // 4. Maintenance expense report
    @Query(value = """
        SELECT
            v.vehicle_id AS vehicleId,
            v.registration_number AS registrationNumber,
            COUNT(m.maintenance_id) AS totalServices,
            COALESCE(SUM(m.cost), 0) AS totalMaintenanceCost
        FROM vehicle v
        LEFT JOIN maintenance m
            ON v.vehicle_id = m.vehicle_id
        GROUP BY v.vehicle_id, v.registration_number
        """, nativeQuery = true)
    List<Object[]> getMaintenanceExpenses();


    // 5. Driver performance report
    @Query(value = """
        SELECT
            d.driver_id AS driverId,
            d.full_name AS driverName,
            COUNT(t.trip_id) AS totalTrips,
            COALESCE(SUM(CASE WHEN t.status = 'COMPLETED'
                THEN 1 ELSE 0 END), 0) AS completedTrips,
            COALESCE(SUM(CASE WHEN t.status = 'CANCELLED'
                THEN 1 ELSE 0 END), 0) AS cancelledTrips
        FROM driver d
        LEFT JOIN trip t
            ON d.driver_id = t.driver_id
        GROUP BY d.driver_id, d.full_name
        """, nativeQuery = true)
    List<Object[]> getDriverPerformance();


    // 6. Monthly fuel and maintenance expenses
    @Query(value = """
        SELECT
            DATE_FORMAT(expense_date, '%Y-%m') AS month,
            SUM(fuel_expense) AS fuelExpense,
            SUM(maintenance_expense) AS maintenanceExpense,
            SUM(fuel_expense + maintenance_expense) AS totalExpense
        FROM (
            SELECT
                DATE(fuel_date) AS expense_date,
                total_cost AS fuel_expense,
                0 AS maintenance_expense
            FROM fuel_log

            UNION ALL

            SELECT
                service_date AS expense_date,
                0 AS fuel_expense,
                cost AS maintenance_expense
            FROM maintenance
        ) AS expenses
        GROUP BY DATE_FORMAT(expense_date, '%Y-%m')
        ORDER BY month DESC
        """, nativeQuery = true)
    List<Object[]> getMonthlyExpenses();
}
