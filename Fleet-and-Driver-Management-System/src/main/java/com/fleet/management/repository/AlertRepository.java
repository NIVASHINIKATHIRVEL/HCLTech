
package com.fleet.management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fleet.management.entity.Alert;

public interface AlertRepository extends JpaRepository<Alert, Long> {

    List<Alert> findByStatus(String status);

    List<Alert> findByAlertType(String alertType);

    boolean existsByDocumentDocumentIdAndAlertTypeAndStatusIn(
        Long documentId,
        String alertType,
        List<String> statuses
    );

    boolean existsByVehicleVehicleIdAndAlertTypeAndStatusIn(
        Long vehicleId,
        String alertType,
        List<String> statuses
    );
}
