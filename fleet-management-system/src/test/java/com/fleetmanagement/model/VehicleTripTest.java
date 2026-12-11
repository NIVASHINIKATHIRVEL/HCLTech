package com.fleetmanagement.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import java.time.LocalDate;

import org.junit.Test;

import com.fleetmanagement.exception.InvalidOperationException;
import com.fleetmanagement.exception.ValidationException;

public class VehicleTripTest {
    @Test
    public void vehicleOdometerCannotDecrease() {
        Vehicle vehicle = new Vehicle("ABC-123", "Transit", "Van", 12000);

        try {
            vehicle.recordOdometer(11999);
            fail("Expected a decreasing odometer reading to be rejected.");
        } catch (InvalidOperationException expected) {
            assertEquals(12000, vehicle.getOdometerKilometres());
        }
    }

    @Test
    public void completedTripReportsDistanceFromReadings() {
        Vehicle vehicle = new Vehicle("ABC-123", "Transit", "Van", 12000);
        Driver driver = new Driver("Sam Driver", "555-0100", "LIC-123", LocalDate.now().plusYears(1));
        Trip trip = new Trip(vehicle.getId(), driver.getId(), LocalDate.now());

        trip.start(12000);
        trip.complete(12175);

        assertEquals(TripStatus.COMPLETED, trip.getStatus());
        assertEquals(175, trip.getDistanceKilometres());
    }

    @Test
    public void tripCannotCompleteWithDecreasingOdometer() {
        Trip trip = new Trip(
                new Vehicle("ABC-123", "Transit", "Van", 12000).getId(),
                new Driver("Sam Driver", "555-0100", "LIC-123", LocalDate.now().plusYears(1)).getId(),
                LocalDate.now());
        trip.start(12000);

        try {
            trip.complete(11999);
            fail("Expected a decreasing trip odometer reading to be rejected.");
        } catch (InvalidOperationException expected) {
            assertEquals(TripStatus.IN_PROGRESS, trip.getStatus());
        }
    }

    @Test
    public void driverCanRenewLicenceWithNewNumberAndExpiry() {
        Driver driver = new Driver("Sam Driver", "555-0100", "LIC-123", LocalDate.of(2026, 12, 31));
        LocalDate newExpiryDate = LocalDate.of(2030, 12, 31);

        driver.renewLicence("LIC-456", newExpiryDate);

        assertEquals("LIC-456", driver.getDrivingLicenceNumber());
        assertEquals(newExpiryDate, driver.getLicenceExpiryDate());
    }

    @Test
    public void invalidLicenceRenewalDoesNotPartiallyUpdateDriver() {
        Driver driver = new Driver("Sam Driver", "555-0100", "LIC-123", LocalDate.of(2026, 12, 31));

        try {
            driver.renewLicence(" ", LocalDate.of(2030, 12, 31));
            fail("Expected a blank licence number to be rejected.");
        } catch (ValidationException expected) {
            assertEquals("LIC-123", driver.getDrivingLicenceNumber());
            assertEquals(LocalDate.of(2026, 12, 31), driver.getLicenceExpiryDate());
        }
    }
}
