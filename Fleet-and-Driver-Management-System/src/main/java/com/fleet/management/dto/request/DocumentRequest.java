
package com.fleet.management.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.*;

public record DocumentRequest(

    @Positive(message = "Vehicle ID must be positive")
    Long vehicleId,

    @Positive(message = "Driver ID must be positive")
    Long driverId,

    @NotBlank(message = "Document type is required")
    @Pattern(
        regexp = "RC|INSURANCE|PUC|PERMIT|DRIVING_LICENSE|FITNESS_CERTIFICATE|OTHER",
        message = "Invalid document type"
    )
    String documentType,

    @NotBlank(message = "Document number is required")
    @Size(max = 100)
    String documentNumber,

    @NotNull(message = "Issue date is required")
    @PastOrPresent(message = "Issue date cannot be in the future")
    LocalDate issueDate,

    @NotNull(message = "Expiry date is required")
    @Future(message = "Expiry date must be in the future")
    LocalDate expiryDate,

    @Size(max = 150)
    String issuingAuthority,

    @NotBlank(message = "Status is required")
    @Pattern(
        regexp = "ACTIVE|EXPIRED|RENEWED|CANCELLED",
        message = "Invalid document status"
    )
    String status

) {}
