
package com.fleet.management.mapper;

import com.fleet.management.entity.Alert;
import com.fleet.management.dto.response.AlertResponse;

public class AlertMapper {

    public static AlertResponse toResponse(Alert alert) {

        return new AlertResponse(

            alert.getAlertId(),

            alert.getVehicle() != null
                ? alert.getVehicle().getVehicleId()
                : null,

            alert.getVehicle() != null
                ? alert.getVehicle().getRegistrationNumber()
                : null,

            alert.getDriver() != null
                ? alert.getDriver().getDriverId()
                : null,

            alert.getDriver() != null
                ? alert.getDriver().getFullName()
                : null,

            alert.getDocument() != null
                ? alert.getDocument().getDocumentId()
                : null,

            alert.getDocument() != null
                ? alert.getDocument().getDocumentType()
                : null,

            alert.getDocument() != null
                ? alert.getDocument().getDocumentNumber()
                : null,

            alert.getAlertType(),
            alert.getMessage(),
            alert.getAlertDate(),
            alert.getStatus(),
            alert.getCreatedAt(),
            alert.getUpdatedAt()
        );
    }
}
