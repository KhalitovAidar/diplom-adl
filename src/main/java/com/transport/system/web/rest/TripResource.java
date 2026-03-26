package com.transport.system.web.rest;

import com.transport.system.domain.Trip;
import com.transport.system.domain.Vehicle;
import com.transport.system.service.TripService;
import com.transport.system.service.dto.TripSuggestionRequest;
import com.transport.system.web.rest.errors.BadRequestAlertException;
import com.transport.system.web.rest.errors.ErrorConstants;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trips")
public class TripResource {

    private final TripService tripService;

    public TripResource(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping("/suggest-vehicle")
    public ResponseEntity<Vehicle> suggestVehicle(@Valid @RequestBody TripSuggestionRequest request) {
        Optional<Vehicle> result = tripService.suggestVehicleForTrip(request);
        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.noContent().build());
    }

    @PostMapping("")
    public ResponseEntity<Trip> createTrip(@Valid @RequestBody Trip trip) {
        if (trip.getId() != null) {
            throw new BadRequestAlertException("Новый рейс не должен содержать ID", "trip", ErrorConstants.ERR_VALIDATION);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.createTrip(trip));
    }

    @GetMapping("/by-date")
    public ResponseEntity<java.util.List<Trip>> getTripsByDate(@RequestParam("date") LocalDate date) {
        return ResponseEntity.ok(tripService.getTripsByDate(date));
    }

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<java.util.List<Trip>> getTripsByVehicleAndDate(
        @PathVariable Long vehicleId,
        @RequestParam("date") LocalDate date
    ) {
        return ResponseEntity.ok(tripService.getTripsByVehicleAndDate(vehicleId, date));
    }

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<java.util.List<Trip>> getTripsByDriverAndDate(@PathVariable Long driverId, @RequestParam("date") LocalDate date) {
        return ResponseEntity.ok(tripService.getTripsByDriverAndDate(driverId, date));
    }
}
