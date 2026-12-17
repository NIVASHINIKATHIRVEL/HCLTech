
package com.fleet.management.mapper;

import com.fleet.management.entity.Document;
import com.fleet.management.dto.response.DocumentResponse;

public class DocumentMapper {

    public static DocumentResponse toResponse(Document document) {

        return new DocumentResponse(
            document.getDocumentId(),

            document.getVehicle() != null
                ? document.getVehicle().getVehicleId()
                : null,

            document.getVehicle() != null
                ? document.getVehicle().getRegistrationNumber()
                : null,

            document.getDriver() != null
                ? document.getDriver().getDriverId()
                : null,

            document.getDriver() != null
                ? document.getDriver().getFullName()
                : null,

            document.getDocumentType(),
            document.getDocumentNumber(),
            document.getIssueDate(),
            document.getExpiryDate(),
            document.getIssuingAuthority(),
            document.getStatus(),
            document.getCreatedAt(),
            document.getUpdatedAt()
        );
    }
}
