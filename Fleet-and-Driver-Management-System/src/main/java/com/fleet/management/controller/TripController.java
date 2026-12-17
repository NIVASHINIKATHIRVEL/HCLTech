
package com.fleet.management.controller;
import com.fleet.management.dto.request.StartTripRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fleet.management.dto.request.CompleteTripRequest;
import com.fleet.management.dto.request.StartTripRequest;
import com.fleet.management.dto.request.TripRequest;
import com.fleet.management.dto.response.TripResponse;
import com.fleet.management.service.TripService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping
    public ResponseEntity<TripResponse> assignTrip(
            @Valid @RequestBody TripRequest request) {

        TripResponse response = tripService.assignTrip(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    @PatchMapping("/{tripId}/start")
public ResponseEntity<TripResponse> startTrip(
        @PathVariable Long tripId,
        @Valid @RequestBody StartTripRequest request) {

    TripResponse response = tripService.startTrip(
        tripId,
        request.startOdometer()
    );

    return ResponseEntity.ok(response);
}


@PatchMapping("/{tripId}/complete")
public ResponseEntity<TripResponse> completeTrip(
        @PathVariable Long tripId,
        @Valid @RequestBody CompleteTripRequest request) {

    TripResponse response = tripService.completeTrip(
        tripId,
        request.endOdometer()
    );

    return ResponseEntity.ok(response);
}

}
