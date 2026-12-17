
package com.fleet.management.mapper;

import com.fleet.management.entity.Maintenance;
import com.fleet.management.dto.response.MaintenanceResponse;

public class MaintenanceMapper {

    public static MaintenanceResponse toResponse(Maintenance maintenance) {

        return new MaintenanceResponse(
            maintenance.getMaintenanceId(),
            maintenance.getVehicle().getVehicleId(),
            maintenance.getVehicle().getRegistrationNumber(),
            maintenance.getMaintenanceType(),
            maintenance.getDescription(),
            maintenance.getServiceDate(),
            maintenance.getOdometerReading(),
            maintenance.getCost(),
            maintenance.getServiceProvider(),
            maintenance.getStatus(),
            maintenance.getNextServiceDate(),
            maintenance.getCreatedAt(),
            maintenance.getUpdatedAt()
        );
    }
}
