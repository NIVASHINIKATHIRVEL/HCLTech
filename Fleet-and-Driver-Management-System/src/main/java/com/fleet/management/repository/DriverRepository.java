
package com.fleet.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fleet.management.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    boolean existsByPhoneNumber(String phoneNumber);

    boolean existsByLicenseNumber(String licenseNumber);
}
