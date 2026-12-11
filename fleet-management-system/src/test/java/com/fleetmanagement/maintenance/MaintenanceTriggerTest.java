package com.fleetmanagement.maintenance;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;

import org.junit.Test;

import com.fleetmanagement.model.Vehicle;

public class MaintenanceTriggerTest {
    @Test
    public void kilometreStrategyIsDueAtThreshold() {
        Vehicle vehicle = new Vehicle("ABC-123", "Transit", "Van", 20000);
        MaintenanceTrigger trigger = new KilometreBasedMaintenance(20000);

        assertTrue(trigger.isDue(vehicle, LocalDate.now()));
        assertFalse(new KilometreBasedMaintenance(20001).isDue(vehicle, LocalDate.now()));
    }

    @Test
    public void timeStrategyIsDueOnItsDueDate() {
        Vehicle vehicle = new Vehicle("ABC-123", "Transit", "Van", 20000);
        LocalDate dueDate = LocalDate.of(2026, 12, 1);
        MaintenanceTrigger trigger = new TimeBasedMaintenance(dueDate);

        assertTrue(trigger.isDue(vehicle, dueDate));
        assertFalse(trigger.isDue(vehicle, dueDate.minusDays(1)));
    }
}
