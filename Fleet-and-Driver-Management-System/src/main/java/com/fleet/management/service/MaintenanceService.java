
package com.fleet.management.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleet.management.dto.request.MaintenanceRequest;
import com.fleet.management.dto.response.MaintenanceResponse;
import com.fleet.management.entity.Maintenance;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.enums.VehicleStatus;
import com.fleet.management.mapper.MaintenanceMapper;
import com.fleet.management.repository.MaintenanceRepository;
import com.fleet.management.repository.VehicleRepository;

@Service
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehicleRepository vehicleRepository;

    private static final Set<String> VALID_STATUSES = Set.of(
        "SCHEDULED",
        "IN_PROGRESS",
        "COMPLETED",
        "CANCELLED"
    );

    public MaintenanceService(
            MaintenanceRepository maintenanceRepository,
            VehicleRepository vehicleRepository) {

        this.maintenanceRepository = maintenanceRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // Create maintenance record
    @Transactional
    public MaintenanceResponse createMaintenance(
            MaintenanceRequest request) {

        Vehicle vehicle = vehicleRepository
                .findById(request.vehicleId())
                .orElseThrow(() ->
                    new IllegalArgumentException("Vehicle not found"));

        validateVehicleForMaintenance(vehicle, request.status());

        if ("IN_PROGRESS".equals(request.status())) {

            boolean activeMaintenance =
                maintenanceRepository
                    .existsByVehicleVehicleIdAndStatus(
                        vehicle.getVehicleId(),
                        "IN_PROGRESS"
                    );

            if (activeMaintenance) {
                throw new IllegalArgumentException(
                    "Vehicle already has an active maintenance record");
            }

            vehicle.markUnderMaintenance();
        }

        Maintenance maintenance = new Maintenance(
            vehicle,
            request.maintenanceType(),
            request.description(),
            request.serviceDate(),
            request.odometerReading(),
            request.cost(),
            request.serviceProvider(),
            request.status(),
            request.nextServiceDate()
        );

        Maintenance savedMaintenance =
                maintenanceRepository.save(maintenance);

        return MaintenanceMapper.toResponse(savedMaintenance);
    }

    // Get all maintenance records
    public Page<MaintenanceResponse> getAllMaintenance(
            Pageable pageable) {

        return maintenanceRepository.findAll(pageable)
                .map(MaintenanceMapper::toResponse);
    }

    // Get maintenance record by ID
    public MaintenanceResponse getMaintenanceById(Long maintenanceId) {

        Maintenance maintenance = maintenanceRepository
                .findById(maintenanceId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Maintenance record not found"));

        return MaintenanceMapper.toResponse(maintenance);
    }

    // Get maintenance records by vehicle
    public Page<MaintenanceResponse> getMaintenanceByVehicle(
            Long vehicleId, Pageable pageable) {

        if (!vehicleRepository.existsById(vehicleId)) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        return maintenanceRepository
                .findByVehicleVehicleId(vehicleId, pageable)
                .map(MaintenanceMapper::toResponse);
    }

    // Get maintenance records by status
    public Page<MaintenanceResponse> getMaintenanceByStatus(
            String status, Pageable pageable) {

        validateStatus(status);

        return maintenanceRepository
                .findByStatus(status, pageable)
                .map(MaintenanceMapper::toResponse);
    }

    // Update maintenance status
    @Transactional
    public MaintenanceResponse updateMaintenanceStatus(
            Long maintenanceId, String status) {

        validateStatus(status);

        Maintenance maintenance = maintenanceRepository
                .findById(maintenanceId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Maintenance record not found"));

        Vehicle vehicle = maintenance.getVehicle();

        if ("IN_PROGRESS".equals(status))
                 {

            validateVehicleForMaintenance(vehicle, status);

            boolean anotherActiveMaintenance =
                maintenanceRepository
                    .existsByVehicleVehicleIdAndStatusAndMaintenanceIdNot(
                        vehicle.getVehicleId(),
                        "IN_PROGRESS",
                        maintenanceId
                    );

            if (anotherActiveMaintenance) {
                throw new IllegalArgumentException(
                    "Vehicle already has another active maintenance record");
            }

            vehicle.markUnderMaintenance();
        }

        maintenance.updateStatus(status);

        // Restore vehicle only when no active maintenance remains
        if ("COMPLETED".equals(status) || "CANCELLED".equals(status)) {

            boolean anotherActiveMaintenance =
                maintenanceRepository
                    .existsByVehicleVehicleIdAndStatusAndMaintenanceIdNot(
                        vehicle.getVehicleId(),
                        "IN_PROGRESS",
                        maintenanceId
                    );

            if (!anotherActiveMaintenance
                    && vehicle.getStatus() == VehicleStatus.MAINTENANCE) {

                vehicle.markAvailable();
            }
        }

        return MaintenanceMapper.toResponse(maintenance);
    }

    // Validate vehicle before starting maintenance
    private void validateVehicleForMaintenance(
            Vehicle vehicle, String status) {

        if ("IN_PROGRESS".equals(status)
                && vehicle.getStatus() == VehicleStatus.IN_USE) {

            throw new IllegalArgumentException(
                "Vehicle is currently in use and cannot enter maintenance");
        }

        if ("IN_PROGRESS".equals(status)
                && vehicle.getStatus() == VehicleStatus.INACTIVE) {

            throw new IllegalArgumentException(
                "Inactive vehicle cannot enter maintenance");
        }
    }

    // Validate maintenance status
    private void validateStatus(String status) {

        if (status == null || !VALID_STATUSES.contains(status)) {
            throw new IllegalArgumentException(
                "Invalid maintenance status");
        }
    }
}
