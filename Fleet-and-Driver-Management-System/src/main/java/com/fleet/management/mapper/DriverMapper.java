
package com.fleet.management.mapper;

import com.fleet.management.dto.request.DriverRequest;
import com.fleet.management.dto.response.DriverResponse;
import com.fleet.management.entity.Driver;

public class DriverMapper {

    private DriverMapper() {
        // Prevent object creation
    }

    // Convert request DTO into Driver entity
    public static Driver toEntity(DriverRequest request) {

        return new Driver(
            request.fullName(),
            request.phoneNumber(),
            request.email(),
            request.licenseNumber(),
            request.licenseExpiryDate()
        );
    }

    // Convert Driver entity into response DTO
    public static DriverResponse toResponse(Driver driver) {

        return new DriverResponse(
            driver.getDriverId(),
            driver.getFullName(),
            driver.getPhoneNumber(),
            driver.getEmail(),
            driver.getLicenseNumber(),
            driver.getLicenseExpiryDate(),
            driver.getStatus(),
            driver.getCreatedAt(),
            driver.getUpdatedAt()
        );
    }
}
