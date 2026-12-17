
package com.fleet.management.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleet.management.dto.request.DocumentRequest;
import com.fleet.management.dto.response.DocumentResponse;
import com.fleet.management.entity.Document;
import com.fleet.management.entity.Driver;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.mapper.DocumentMapper;
import com.fleet.management.repository.DocumentRepository;
import com.fleet.management.repository.DriverRepository;
import com.fleet.management.repository.VehicleRepository;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public DocumentService(
            DocumentRepository documentRepository,
            VehicleRepository vehicleRepository,
            DriverRepository driverRepository) {

        this.documentRepository = documentRepository;
        this.vehicleRepository = vehicleRepository;
        this.driverRepository = driverRepository;
    }

    @Transactional
    public DocumentResponse createDocument(DocumentRequest request) {

        // Exactly one owner must be provided
        boolean hasVehicle = request.vehicleId() != null;
        boolean hasDriver = request.driverId() != null;

        if (hasVehicle == hasDriver) {
            throw new IllegalArgumentException(
                "A document must belong to exactly one vehicle or driver"
            );
        }

        // Validate document owner based on document type
        if ("DRIVING_LICENSE".equals(request.documentType()) && !hasDriver) {
            throw new IllegalArgumentException(
                "Driving licence must belong to a driver"
            );
        }

        if (!"DRIVING_LICENSE".equals(request.documentType()) && !hasVehicle) {
            throw new IllegalArgumentException(
                "This document type must belong to a vehicle"
            );
        }

        // Validate dates
        if (request.expiryDate().isBefore(request.issueDate())) {
            throw new IllegalArgumentException(
                "Expiry date cannot be before issue date"
            );
        }

        // Check duplicate document number
        if (documentRepository.existsByDocumentNumber(
                request.documentNumber())) {
            throw new IllegalArgumentException(
                "Document number already exists"
            );
        }

        Vehicle vehicle = null;
        Driver driver = null;

        if (hasVehicle) {
            vehicle = vehicleRepository.findById(request.vehicleId())
                .orElseThrow(() -> new IllegalArgumentException(
                    "Vehicle not found"
                ));
        }

        if (hasDriver) {
            driver = driverRepository.findById(request.driverId())
                .orElseThrow(() -> new IllegalArgumentException(
                    "Driver not found"
                ));
        }

        // Automatically mark past-expiry documents as EXPIRED
        String status = request.status();

        if (request.expiryDate().isBefore(LocalDate.now())
                && !"CANCELLED".equals(status)
                && !"RENEWED".equals(status)) {
            status = "EXPIRED";
        }

        Document document = new Document(
            vehicle,
            driver,
            request.documentType(),
            request.documentNumber(),
            request.issueDate(),
            request.expiryDate(),
            request.issuingAuthority(),
            status
        );

        return DocumentMapper.toResponse(
            documentRepository.save(document)
        );
    }

    @Transactional(readOnly = true)
    public List<DocumentResponse> getAllDocuments() {

        return documentRepository.findAll()
            .stream()
            .map(DocumentMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public DocumentResponse getDocumentById(Long id) {

        Document document = documentRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Document not found"
            ));

        return DocumentMapper.toResponse(document);
    }

    @Transactional(readOnly = true)
    public List<DocumentResponse> getDocumentsByVehicle(Long vehicleId) {

        return documentRepository.findByVehicleVehicleId(vehicleId)
            .stream()
            .map(DocumentMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<DocumentResponse> getDocumentsByDriver(Long driverId) {

        return documentRepository.findByDriverDriverId(driverId)
            .stream()
            .map(DocumentMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<DocumentResponse> getDocumentsByStatus(String status) {

        return documentRepository.findByStatus(status)
            .stream()
            .map(DocumentMapper::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<DocumentResponse> getExpiringDocuments(int days) {

        if (days < 0) {
            throw new IllegalArgumentException(
                "Days cannot be negative"
            );
        }

        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(days);

        return documentRepository.findByExpiryDateBetween(today, endDate)
            .stream()
            .filter(document ->
                !"CANCELLED".equals(document.getStatus())
                && !"RENEWED".equals(document.getStatus())
            )
            .map(DocumentMapper::toResponse)
            .toList();
    }
}
