
package com.fleet.management.mapper;

import com.fleet.management.dto.request.VehicleRequest;
import com.fleet.management.dto.response.VehicleResponse;
import com.fleet.management.entity.Vehicle;

public class VehicleMapper {

    private VehicleMapper() {
        // Prevent object creation
    }

    public static Vehicle toEntity(VehicleRequest request) {
        return new Vehicle(
            request.registrationNumber(),
            request.vehicleType(),
            request.manufacturer(),
            request.model(),
            request.manufactureYear(),
            request.capacityKg(),
            request.currentOdometer()
        );
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
            vehicle.getVehicleId(),
            vehicle.getRegistrationNumber(),
            vehicle.getVehicleType(),
            vehicle.getManufacturer(),
            vehicle.getModel(),
            vehicle.getManufactureYear(),
            vehicle.getCapacityKg(),
            vehicle.getCurrentOdometer(),
            vehicle.getStatus(),
            vehicle.getCreatedAt(),
            vehicle.getUpdatedAt()
        );
    }
}
