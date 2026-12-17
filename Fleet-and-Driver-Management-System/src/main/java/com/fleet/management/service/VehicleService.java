
package com.fleet.management.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fleet.management.dto.request.VehicleRequest;
import com.fleet.management.dto.response.VehicleResponse;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.mapper.VehicleMapper;
import com.fleet.management.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    // Constructor-based dependency injection
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Register a new vehicle
    @Transactional
    public VehicleResponse registerVehicle(VehicleRequest request) {

        if (vehicleRepository.existsByRegistrationNumber(
                request.registrationNumber())) {

            throw new IllegalArgumentException(
                "Vehicle registration number already exists"
            );
        }

        Vehicle vehicle = VehicleMapper.toEntity(request);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return VehicleMapper.toResponse(savedVehicle);
    }

    // Retrieve vehicles with pagination
    @Transactional(readOnly = true)
    public Page<VehicleResponse> getAllVehicles(Pageable pageable) {

        return vehicleRepository.findAll(pageable)
                .map(VehicleMapper::toResponse);
    }
}
