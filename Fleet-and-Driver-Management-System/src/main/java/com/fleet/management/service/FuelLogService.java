
package com.fleet.management.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fleet.management.dto.request.FuelLogRequest;
import com.fleet.management.dto.response.FuelLogResponse;
import com.fleet.management.entity.FuelLog;
import com.fleet.management.entity.Trip;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.mapper.FuelLogMapper;
import com.fleet.management.repository.FuelLogRepository;
import com.fleet.management.repository.TripRepository;
import com.fleet.management.repository.VehicleRepository;

@Service
public class FuelLogService {

    private final FuelLogRepository fuelLogRepository;
    private final VehicleRepository vehicleRepository;
    private final TripRepository tripRepository;

    // Constructor injection
    public FuelLogService(
            FuelLogRepository fuelLogRepository,
            VehicleRepository vehicleRepository,
            TripRepository tripRepository) {

        this.fuelLogRepository = fuelLogRepository;
        this.vehicleRepository = vehicleRepository;
        this.tripRepository = tripRepository;
    }

    // Create a fuel record
    @Transactional
    public FuelLogResponse createFuelLog(FuelLogRequest request) {

        // Find vehicle
        Vehicle vehicle = vehicleRepository
                .findById(request.vehicleId())
                .orElseThrow(() ->
                    new IllegalArgumentException("Vehicle not found"));

        // Find trip if provided
        Trip trip = null;

        if (request.tripId() != null) {

            trip = tripRepository.findById(request.tripId())
                    .orElseThrow(() ->
                        new IllegalArgumentException("Trip not found"));

            // Verify that trip belongs to this vehicle
            if (!trip.getVehicle().getVehicleId()
                    .equals(vehicle.getVehicleId())) {

                throw new IllegalArgumentException(
                    "Selected trip does not belong to this vehicle");
            }
        }

        // Calculate total fuel cost automatically
        BigDecimal totalCost = request.quantityLitres()
                .multiply(request.pricePerLitre())
                .setScale(2, RoundingMode.HALF_UP);

        // Create fuel log
        FuelLog fuelLog = new FuelLog(
                vehicle,
                trip,
                request.fuelType(),
                request.quantityLitres(),
                request.pricePerLitre(),
                totalCost,
                request.odometerReading(),
                request.fuelDate(),
                request.fuelStation()
        );

        // Save and return response
        FuelLog savedFuelLog = fuelLogRepository.save(fuelLog);

        return FuelLogMapper.toResponse(savedFuelLog);
    }

    // Retrieve all fuel records with pagination
    public Page<FuelLogResponse> getAllFuelLogs(Pageable pageable) {

        return fuelLogRepository.findAll(pageable)
                .map(FuelLogMapper::toResponse);
    }

    // Retrieve one fuel record
    public FuelLogResponse getFuelLogById(Long fuelLogId) {

        FuelLog fuelLog = fuelLogRepository.findById(fuelLogId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Fuel log not found"));

        return FuelLogMapper.toResponse(fuelLog);
    }

    // Retrieve fuel records for a particular vehicle
    public Page<FuelLogResponse> getFuelLogsByVehicle(
            Long vehicleId, Pageable pageable) {

        if (!vehicleRepository.existsById(vehicleId)) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        return fuelLogRepository
                .findByVehicleVehicleId(vehicleId, pageable)
                .map(FuelLogMapper::toResponse);
    }
}
