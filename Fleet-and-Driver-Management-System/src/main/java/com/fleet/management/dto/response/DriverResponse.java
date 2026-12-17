
package com.fleet.management.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fleet.management.enums.DriverStatus;

public record DriverResponse(
    Long driverId,
    String fullName,
    String phoneNumber,
    String email,
    String licenseNumber,
    LocalDate licenseExpiryDate,
    DriverStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
