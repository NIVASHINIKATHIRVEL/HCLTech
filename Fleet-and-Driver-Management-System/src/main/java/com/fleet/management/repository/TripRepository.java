
package com.fleet.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fleet.management.entity.Trip;
import com.fleet.management.enums.TripStatus;
import java.util.List;
public interface TripRepository extends JpaRepository<Trip, Long> {

    boolean existsByDriverDriverIdAndStatusIn(
    Long driverId,
    List<TripStatus> statuses
);

boolean existsByVehicleVehicleIdAndStatusIn(
    Long vehicleId,
    List<TripStatus> statuses
);
}
