
package com.fleet.management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.fleet.management.dto.request.DocumentRequest;
import com.fleet.management.dto.response.DocumentResponse;
import com.fleet.management.service.DocumentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    // Register a new document
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponse createDocument(
            @Valid @RequestBody DocumentRequest request) {

        return documentService.createDocument(request);
    }

    // Get all documents
    @GetMapping
    public List<DocumentResponse> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    // Get document by ID
    @GetMapping("/{id}")
    public DocumentResponse getDocumentById(
            @PathVariable Long id) {

        return documentService.getDocumentById(id);
    }

    // Get documents belonging to a vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public List<DocumentResponse> getDocumentsByVehicle(
            @PathVariable Long vehicleId) {

        return documentService.getDocumentsByVehicle(vehicleId);
    }

    // Get documents belonging to a driver
    @GetMapping("/driver/{driverId}")
    public List<DocumentResponse> getDocumentsByDriver(
            @PathVariable Long driverId) {

        return documentService.getDocumentsByDriver(driverId);
    }

    // Filter documents by status
    @GetMapping("/status/{status}")
    public List<DocumentResponse> getDocumentsByStatus(
            @PathVariable String status) {

        return documentService.getDocumentsByStatus(status);
    }

    // Get documents expiring within specified days
    @GetMapping("/expiring")
    public List<DocumentResponse> getExpiringDocuments(
            @RequestParam(defaultValue = "30") int days) {

        return documentService.getExpiringDocuments(days);
    }
}
