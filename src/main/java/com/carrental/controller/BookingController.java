package com.carrental.controller;

import com.carrental.dto.BookingRequest;
import com.carrental.dto.BookingResponse;
import com.carrental.entity.BookingStatus;
import com.carrental.service.BookingService;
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
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "Bookings", description = "Booking creation and management endpoints")
public class BookingController {

    private final BookingService bookingService;

    /**
     * POST /api/bookings - Create a new booking
     */
    @PostMapping
    @Operation(summary = "Create a booking", description = "Customer: book a car for a date range. Total price is auto-calculated.")
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * GET /api/bookings - Get all bookings (Admin) or by customer (?customerId=...)
     */
    @GetMapping
    @Operation(summary = "Get all bookings", description = "Admin: list all bookings. Customer: filter by ?customerId={id}")
    public ResponseEntity<List<BookingResponse>> getBookings(
            @RequestParam(required = false)
            @Parameter(description = "Filter bookings by customer ID") Long customerId) {
        if (customerId != null) {
            return ResponseEntity.ok(bookingService.getBookingsByCustomer(customerId));
        }
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    /**
     * GET /api/bookings/{id} - Get booking by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get booking by ID", description = "Retrieve a specific booking's details")
    public ResponseEntity<BookingResponse> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    /**
     * DELETE /api/bookings/{id} - Cancel a booking
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Cancel a booking", description = "Customer: cancel a booking. Car availability is restored automatically.")
    public ResponseEntity<BookingResponse> cancelBooking(@PathVariable Long id) {
        BookingResponse response = bookingService.cancelBooking(id);
        return ResponseEntity.ok(response);
    }

    /**
     * PATCH /api/bookings/{id}/status - Update booking status (Admin)
     */
    @PatchMapping("/{id}/status")
    @Operation(summary = "Update booking status", description = "Admin: change booking status to CONFIRMED or CANCELLED")
    public ResponseEntity<BookingResponse> updateBookingStatus(
            @PathVariable Long id,
            @RequestParam
            @Parameter(description = "New booking status", example = "CONFIRMED") BookingStatus status) {
        return ResponseEntity.ok(bookingService.updateBookingStatus(id, status));
    }
}
