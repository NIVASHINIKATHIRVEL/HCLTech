
package com.fleet.management.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.fleet.management.dto.request.FuelLogRequest;
import com.fleet.management.dto.response.FuelLogResponse;
import com.fleet.management.service.FuelLogService;

@RestController
@RequestMapping("/api/fuel-logs")
public class FuelLogController {

    private final FuelLogService fuelLogService;

    // Constructor injection
    public FuelLogController(FuelLogService fuelLogService) {
        this.fuelLogService = fuelLogService;
    }

    // Create fuel record
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FuelLogResponse createFuelLog(
            @Valid @RequestBody FuelLogRequest request) {

        return fuelLogService.createFuelLog(request);
    }

    // Get all fuel records with pagination
    @GetMapping
    public Page<FuelLogResponse> getAllFuelLogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("fuelDate").descending()
        );

        return fuelLogService.getAllFuelLogs(pageable);
    }

    // Get fuel record by ID
    @GetMapping("/{fuelLogId}")
    public FuelLogResponse getFuelLogById(
            @PathVariable Long fuelLogId) {

        return fuelLogService.getFuelLogById(fuelLogId);
    }

    // Get fuel records by vehicle ID
    @GetMapping("/vehicle/{vehicleId}")
    public Page<FuelLogResponse> getFuelLogsByVehicle(
            @PathVariable Long vehicleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("fuelDate").descending()
        );

        return fuelLogService.getFuelLogsByVehicle(
                vehicleId, pageable
        );
    }
}
