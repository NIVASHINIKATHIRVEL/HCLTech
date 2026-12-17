
package com.fleet.management.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record DocumentResponse(

    Long documentId,

    Long vehicleId,

    String vehicleRegistrationNumber,

    Long driverId,

    String driverName,

    String documentType,

    String documentNumber,

    LocalDate issueDate,

    LocalDate expiryDate,

    String issuingAuthority,

    String status,

    LocalDateTime createdAt,

    LocalDateTime updatedAt

) {}
