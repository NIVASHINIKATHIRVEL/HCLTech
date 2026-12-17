
package com.fleet.management.mapper;

import com.fleet.management.entity.FuelLog;
import com.fleet.management.dto.response.FuelLogResponse;

public class FuelLogMapper {

    public static FuelLogResponse toResponse(FuelLog log) {

        return new FuelLogResponse(
            log.getFuelLogId(),
            log.getVehicle().getVehicleId(),
            log.getVehicle().getRegistrationNumber(),
            log.getTrip() != null
                ? log.getTrip().getTripId()
                : null,
            log.getFuelType(),
            log.getQuantityLitres(),
            log.getPricePerLitre(),
            log.getTotalCost(),
            log.getOdometerReading(),
            log.getFuelDate(),
            log.getFuelStation(),
            log.getCreatedAt()
        );
    }
}
