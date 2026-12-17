
package com.fleet.management.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.fleet.management.service.AlertService;

@Component
public class AlertScheduler {

    private final AlertService alertService;

    public AlertScheduler(AlertService alertService) {
        this.alertService = alertService;
    }

    // Runs every day at 8:00 AM
    @Scheduled(cron = "0 0 8 * * *")
    public void generateDailyAlerts() {

        int count = alertService.generateAlerts();

        System.out.println(
            "Daily alert generation completed. New alerts: " + count
        );
    }
}
