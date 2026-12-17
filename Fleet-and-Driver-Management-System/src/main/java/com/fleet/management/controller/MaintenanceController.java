
package com.fleet.management.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.fleet.management.dto.request.MaintenanceRequest;
import com.fleet.management.dto.response.MaintenanceResponse;
import com.fleet.management.service.MaintenanceService;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    // Constructor injection
    public MaintenanceController(
            MaintenanceService maintenanceService) {
        this.maintenanceService = maintenanceService;
    }

    // Create maintenance record
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceResponse createMaintenance(
            @Valid @RequestBody MaintenanceRequest request) {

        return maintenanceService.createMaintenance(request);
    }

    // Get all maintenance records
    @GetMapping
    public Page<MaintenanceResponse> getAllMaintenance(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("serviceDate").descending()
        );

        return maintenanceService.getAllMaintenance(pageable);
    }

    // Get maintenance record by ID
    @GetMapping("/{maintenanceId}")
    public MaintenanceResponse getMaintenanceById(
            @PathVariable Long maintenanceId) {

        return maintenanceService.getMaintenanceById(maintenanceId);
    }

    // Get maintenance records by vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public Page<MaintenanceResponse> getMaintenanceByVehicle(
            @PathVariable Long vehicleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("serviceDate").descending()
        );

        return maintenanceService.getMaintenanceByVehicle(
            vehicleId, pageable
        );
    }

    // Get maintenance records by status
    @GetMapping("/status/{status}")
    public Page<MaintenanceResponse> getMaintenanceByStatus(
            @PathVariable String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("serviceDate").descending()
        );

        return maintenanceService.getMaintenanceByStatus(
            status.toUpperCase(), pageable
        );
    }

    // Update maintenance status
    @PatchMapping("/{maintenanceId}/status")
    public MaintenanceResponse updateMaintenanceStatus(
            @PathVariable Long maintenanceId,
            @RequestParam String status) {

        return maintenanceService.updateMaintenanceStatus(
            maintenanceId, status.toUpperCase()
        );
    }
}
