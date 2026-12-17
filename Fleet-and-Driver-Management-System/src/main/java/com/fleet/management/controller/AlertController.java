
package com.fleet.management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.fleet.management.dto.response.AlertResponse;
import com.fleet.management.service.AlertService;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    // Manually trigger alert generation
    @PostMapping("/generate")
    public String generateAlerts() {

        int count = alertService.generateAlerts();

        return count + " new alerts generated successfully";
    }

    // Get all alerts
    @GetMapping
    public List<AlertResponse> getAllAlerts() {

        return alertService.getAllAlerts();
    }

    // Get alert by ID
    @GetMapping("/{id}")
    public AlertResponse getAlertById(
            @PathVariable Long id) {

        return alertService.getAlertById(id);
    }

    // Get pending alerts
    @GetMapping("/pending")
    public List<AlertResponse> getPendingAlerts() {

        return alertService.getPendingAlerts();
    }

    // Get alerts by type
    @GetMapping("/type/{type}")
    public List<AlertResponse> getAlertsByType(
            @PathVariable String type) {

        return alertService.getAlertsByType(type);
    }

    // Update alert status
    @PatchMapping("/{id}/status")
    public AlertResponse updateAlertStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return alertService.updateAlertStatus(id, status);
    }
}
