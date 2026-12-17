
package com.fleet.management.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleet.management.dto.request.DriverRequest;
import com.fleet.management.dto.response.DriverResponse;
import com.fleet.management.service.DriverService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    // Constructor-based dependency injection
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Register a new driver
    @PostMapping
    public ResponseEntity<DriverResponse> registerDriver(
            @Valid @RequestBody DriverRequest request) {

        DriverResponse response =
                driverService.registerDriver(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // Retrieve drivers with pagination
    @GetMapping
    public ResponseEntity<Page<DriverResponse>> getAllDrivers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                "Page must be non-negative and size must be between 1 and 100"
            );
        }

        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by("driverId").descending()
        );

        return ResponseEntity.ok(
            driverService.getAllDrivers(pageable)
        );
    }
}
