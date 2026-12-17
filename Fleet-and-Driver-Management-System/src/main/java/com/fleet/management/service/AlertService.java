
package com.fleet.management.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleet.management.dto.response.AlertResponse;
import com.fleet.management.entity.Alert;
import com.fleet.management.entity.Document;
import com.fleet.management.entity.Maintenance;
import com.fleet.management.entity.Vehicle;

import com.fleet.management.mapper.AlertMapper;

import com.fleet.management.repository.AlertRepository;
import com.fleet.management.repository.DocumentRepository;
import com.fleet.management.repository.MaintenanceRepository;

@Service
public class AlertService {

    private final AlertRepository alertRepository;
    private final DocumentRepository documentRepository;
    private final MaintenanceRepository maintenanceRepository;

    public AlertService(
            AlertRepository alertRepository,
            DocumentRepository documentRepository,
            MaintenanceRepository maintenanceRepository) {

        this.alertRepository = alertRepository;
        this.documentRepository = documentRepository;
        this.maintenanceRepository = maintenanceRepository;
    }

    private static final List<String> ACTIVE_ALERT_STATUSES =
        List.of("PENDING", "ACKNOWLEDGED");

    // Generate alerts automatically
    @Transactional
    public int generateAlerts() {

        int generatedCount = 0;

        LocalDate today = LocalDate.now();
        LocalDate documentLimit = today.plusDays(30);
        LocalDate maintenanceLimit = today.plusDays(7);

        // Check all documents
        List<Document> documents = documentRepository.findAll();

        for (Document document : documents) {

            if ("CANCELLED".equals(document.getStatus())
                    || "RENEWED".equals(document.getStatus())) {
                continue;
            }

            LocalDate expiryDate = document.getExpiryDate();

            boolean expired = expiryDate.isBefore(today);

            boolean expiringSoon =
                !expired
                && !expiryDate.isAfter(documentLimit);

            if (!expired && !expiringSoon) {
                continue;
            }

            String alertType;

            if (expired) {
                alertType = "DOCUMENT_EXPIRED";
            } else if ("DRIVING_LICENSE".equals(
                    document.getDocumentType())) {
                alertType = "LICENSE_EXPIRY";
            } else {
                alertType = "DOCUMENT_EXPIRY";
            }

            boolean alreadyExists =
                alertRepository
                    .existsByDocumentDocumentIdAndAlertTypeAndStatusIn(
                        document.getDocumentId(),
                        alertType,
                        ACTIVE_ALERT_STATUSES
                    );

            if (alreadyExists) {
                continue;
            }

            Vehicle vehicle = document.getVehicle();

            String message;

            if (expired) {
                message = document.getDocumentType()
                    + " has expired. Document number: "
                    + document.getDocumentNumber();
            } else {
                message = document.getDocumentType()
                    + " is expiring on "
                    + expiryDate
                    + ". Document number: "
                    + document.getDocumentNumber();
            }

            Alert alert = new Alert(
                vehicle,
                document.getDriver(),
                document,
                alertType,
                message,
                LocalDateTime.now(),
                "PENDING"
            );

            alertRepository.save(alert);
            generatedCount++;
        }

        // Check upcoming vehicle maintenance
        List<Maintenance> maintenanceRecords =
            maintenanceRepository.findAll();

        for (Maintenance maintenance : maintenanceRecords) {

            if (maintenance.getNextServiceDate() == null) {
                continue;
            }

            if ("COMPLETED".equals(maintenance.getStatus())
                    || "CANCELLED".equals(maintenance.getStatus())) {
                continue;
            }

            LocalDate serviceDate = maintenance.getNextServiceDate();

            if (serviceDate.isBefore(today)
                    || serviceDate.isAfter(maintenanceLimit)) {
                continue;
            }

            Vehicle vehicle = maintenance.getVehicle();

            boolean alreadyExists =
                alertRepository
                    .existsByVehicleVehicleIdAndAlertTypeAndStatusIn(
                        vehicle.getVehicleId(),
                        "MAINTENANCE_DUE",
                        ACTIVE_ALERT_STATUSES
                    );

            if (alreadyExists) {
                continue;
            }

            String message =
                "Maintenance is due for vehicle "
                + vehicle.getRegistrationNumber()
                + " on "
                + serviceDate;

            Alert alert = new Alert(
                vehicle,
                null,
                null,
                "MAINTENANCE_DUE",
                message,
                LocalDateTime.now(),
                "PENDING"
            );

            alertRepository.save(alert);
            generatedCount++;
        }

        return generatedCount;
    }

    // Retrieve all alerts
    @Transactional(readOnly = true)
    public List<AlertResponse> getAllAlerts() {

        return alertRepository.findAll()
            .stream()
            .map(AlertMapper::toResponse)
            .toList();
    }

    // Retrieve alert by ID
    @Transactional(readOnly = true)
    public AlertResponse getAlertById(Long id) {

        Alert alert = alertRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Alert not found"
            ));

        return AlertMapper.toResponse(alert);
    }

    // Retrieve pending alerts
    @Transactional(readOnly = true)
    public List<AlertResponse> getPendingAlerts() {

        return alertRepository.findByStatus("PENDING")
            .stream()
            .map(AlertMapper::toResponse)
            .toList();
    }

    // Filter alerts by type
    @Transactional(readOnly = true)
    public List<AlertResponse> getAlertsByType(String type) {

        return alertRepository.findByAlertType(type)
            .stream()
            .map(AlertMapper::toResponse)
            .toList();
    }

    // Update alert status
    @Transactional
    public AlertResponse updateAlertStatus(
            Long id,
            String status) {

        if (!List.of(
                "PENDING",
                "ACKNOWLEDGED",
                "RESOLVED"
            ).contains(status)) {

            throw new IllegalArgumentException(
                "Invalid alert status"
            );
        }

        Alert alert = alertRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Alert not found"
            ));

        alert.updateStatus(status);

        return AlertMapper.toResponse(
            alertRepository.save(alert)
        );
    }
}
