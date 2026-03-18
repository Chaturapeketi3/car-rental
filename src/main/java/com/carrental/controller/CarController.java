package com.carrental.controller;

import com.carrental.dto.CarRequest;
import com.carrental.dto.CarResponse;
import com.carrental.service.CarService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Cars", description = "Car management and browsing endpoints")
public class CarController {

    private final CarService carService;

    @GetMapping
    @Operation(summary = "Get all cars", description = "Get all cars, filter by availability (?available=true), or search (?keyword=Toyota)")
    public ResponseEntity<List<CarResponse>> getCars(
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) String keyword) {

        if (keyword != null && !keyword.isBlank()) {
            return ResponseEntity.ok(carService.searchCars(keyword));
        }
        if (Boolean.TRUE.equals(available)) {
            return ResponseEntity.ok(carService.getAvailableCars());
        }
        return ResponseEntity.ok(carService.getAllCars());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get car by ID", description = "Retrieve full details of a specific car")
    public ResponseEntity<CarResponse> getCarById(@PathVariable Long id) {
        return ResponseEntity.ok(carService.getCarById(id));
    }

    @PostMapping
    @Operation(summary = "Add a new car", description = "Admin: add a new car to the fleet")
    public ResponseEntity<CarResponse> addCar(
            @Parameter(description = "ID of the user making the request")
            @RequestHeader("X-User-Id") Long requesterId,
            @Valid @RequestBody CarRequest request) {
        CarResponse response = carService.addCar(requesterId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update car", description = "Admin: update an existing car's details")
    public ResponseEntity<CarResponse> updateCar(
            @Parameter(description = "ID of the user making the request")
            @RequestHeader("X-User-Id") Long requesterId,
            @PathVariable Long id,
            @Valid @RequestBody CarRequest request) {
        return ResponseEntity.ok(carService.updateCar(requesterId, id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete car", description = "Admin: remove a car from the fleet")
    public ResponseEntity<Void> deleteCar(
            @Parameter(description = "ID of the user making the request")
            @RequestHeader("X-User-Id") Long requesterId,
            @PathVariable Long id) {
        carService.deleteCar(requesterId, id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/availability")
    @Operation(summary = "Toggle car availability", description = "Admin: mark a car as available or unavailable")
    public ResponseEntity<CarResponse> updateAvailability(
            @Parameter(description = "ID of the user making the request")
            @RequestHeader("X-User-Id") Long requesterId,
            @PathVariable Long id,
            @RequestParam boolean available) {
        return ResponseEntity.ok(carService.updateAvailability(requesterId, id, available));
    }
}