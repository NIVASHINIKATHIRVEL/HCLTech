
package com.fleet.management.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.fleet.management.dto.request.DriverRequest;
import com.fleet.management.dto.response.DriverResponse;
import com.fleet.management.entity.Driver;
import com.fleet.management.mapper.DriverMapper;
import com.fleet.management.repository.DriverRepository;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    // Constructor-based dependency injection
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    // Register a new driver
    @Transactional
    public DriverResponse registerDriver(DriverRequest request) {

        if (driverRepository.existsByPhoneNumber(
                request.phoneNumber())) {

            throw new IllegalArgumentException(
                "Phone number already registered"
            );
        }

        if (driverRepository.existsByLicenseNumber(
                request.licenseNumber())) {

            throw new IllegalArgumentException(
                "Driving licence number already registered"
            );
        }

        Driver driver = DriverMapper.toEntity(request);

        Driver savedDriver = driverRepository.save(driver);

        return DriverMapper.toResponse(savedDriver);
    }

    // Retrieve drivers with pagination
    @Transactional(readOnly = true)
    public Page<DriverResponse> getAllDrivers(Pageable pageable) {

        return driverRepository.findAll(pageable)
                .map(DriverMapper::toResponse);
    }
}
