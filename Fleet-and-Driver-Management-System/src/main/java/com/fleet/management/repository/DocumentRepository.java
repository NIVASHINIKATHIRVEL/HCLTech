
package com.fleet.management.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fleet.management.entity.Document;

public interface DocumentRepository
        extends JpaRepository<Document, Long> {

    boolean existsByDocumentNumber(String documentNumber);
    List<Document> findByVehicleVehicleId(Long vehicleId);

    List<Document> findByDriverDriverId(Long driverId);

    List<Document> findByStatus(String status);

    List<Document> findByExpiryDateBetween(
        LocalDate startDate,
        LocalDate endDate
    );
    
}
