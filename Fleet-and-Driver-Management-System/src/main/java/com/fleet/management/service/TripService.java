
package com.fleet.management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.fleet.management.entity.Driver;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.dto.request.TripRequest;
import com.fleet.management.dto.response.TripResponse;
import com.fleet.management.entity.Trip;
import com.fleet.management.entity.Driver;
import com.fleet.management.entity.Vehicle;
import com.fleet.management.enums.DriverStatus;
import com.fleet.management.enums.TripStatus;
import com.fleet.management.enums.VehicleStatus;
import com.fleet.management.mapper.TripMapper;
import com.fleet.management.repository.DriverRepository;
import com.fleet.management.repository.VehicleRepository;
import com.fleet.management.repository.TripRepository;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;

    public TripService(
            TripRepository tripRepository,
            DriverRepository driverRepository,
            VehicleRepository vehicleRepository) {

        this.tripRepository = tripRepository;
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public TripResponse assignTrip(TripRequest request) {

        Driver driver = driverRepository.findById(request.driverId())
            .orElseThrow(() ->
                new IllegalArgumentException("Driver not found"));

        Vehicle vehicle = vehicleRepository.findById(request.vehicleId())
            .orElseThrow(() ->
                new IllegalArgumentException("Vehicle not found"));

        if (driver.getStatus() != DriverStatus.AVAILABLE) {
            throw new IllegalArgumentException(
                "Driver is not available");
        }

        if (vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            throw new IllegalArgumentException(
                "Vehicle is not available");
        }

        List<TripStatus> activeStatuses = List.of(
            TripStatus.ASSIGNED,
            TripStatus.IN_PROGRESS
        );

        boolean driverHasActiveTrip =
            tripRepository.existsByDriverDriverIdAndStatusIn(
                driver.getDriverId(), activeStatuses);

        if (driverHasActiveTrip) {
            throw new IllegalArgumentException(
                "Driver already has an active trip");
        }

        boolean vehicleHasActiveTrip =
            tripRepository.existsByVehicleVehicleIdAndStatusIn(
                vehicle.getVehicleId(), activeStatuses);

        if (vehicleHasActiveTrip) {
            throw new IllegalArgumentException(
                "Vehicle already has an active trip");
        }

        Trip trip = new Trip(
            vehicle,
            driver,
            request.sourceLocation(),
            request.destinationLocation(),
            request.scheduledStart()
        );

        Trip savedTrip = tripRepository.save(trip);

        return TripMapper.toResponse(savedTrip);
    }

    @Transactional
public TripResponse startTrip(Long tripId, Long startOdometer) {

    Trip trip = tripRepository.findById(tripId)
        .orElseThrow(() ->
            new IllegalArgumentException("Trip not found"));

    if (trip.getStatus() != TripStatus.ASSIGNED) {
        throw new IllegalArgumentException(
            "Only assigned trips can be started");
    }

    Driver driver = trip.getDriver();
    Vehicle vehicle = trip.getVehicle();

    if (driver.getStatus() != DriverStatus.AVAILABLE) {
        throw new IllegalArgumentException(
            "Driver is not available");
    }

    if (vehicle.getStatus() != VehicleStatus.AVAILABLE) {
        throw new IllegalArgumentException(
            "Vehicle is not available");
    }

    trip.startTrip(startOdometer);
    driver.markOnTrip();
    vehicle.markInUse();

    return TripMapper.toResponse(trip);
}


@Transactional
public TripResponse completeTrip(Long tripId, Long endOdometer) {

    Trip trip = tripRepository.findById(tripId)
        .orElseThrow(() ->
            new IllegalArgumentException("Trip not found"));

    if (trip.getStatus() != TripStatus.IN_PROGRESS) {
        throw new IllegalArgumentException(
            "Only trips in progress can be completed");
    }

    Driver driver = trip.getDriver();
    Vehicle vehicle = trip.getVehicle();

    // Complete the trip
    trip.completeTrip(endOdometer);

    // Make driver available again
    driver.markAvailable();

    // Make vehicle available again
    vehicle.markAvailable();

    // Update vehicle's current odometer
    vehicle.updateOdometer(endOdometer);

    return TripMapper.toResponse(trip);
}

}
