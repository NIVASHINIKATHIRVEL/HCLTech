
package com.fleet.management.dto.response;

import java.time.LocalDateTime;

public record AlertResponse(

    Long alertId,

    Long vehicleId,
    String vehicleRegistrationNumber,

    Long driverId,
    String driverName,

    Long documentId,
    String documentType,
    String documentNumber,

    String alertType,
    String message,
    LocalDateTime alertDate,
    String status,

    LocalDateTime createdAt,
    LocalDateTime updatedAt

) {}
