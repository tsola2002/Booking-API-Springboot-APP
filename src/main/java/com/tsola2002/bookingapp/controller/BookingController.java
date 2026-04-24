package com.tsola2002.bookingapp.controller;

import com.tsola2002.bookingapp.dto.BookingRequest;
import com.tsola2002.bookingapp.entity.Booking;
import com.tsola2002.bookingapp.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Bookings Management", description = "APIs for creating and managing bookings associated with events")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Operation(
            summary = "Book a seat for an event",
            description = "Creates a booking for a given event. Ensures event is open, not full, and prevents duplicate bookings."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Booking successful"),
            @ApiResponse(responseCode = "400", description = "Invalid booking request"),
            @ApiResponse(responseCode = "404", description = "Event not found")
    })
    @PostMapping("/events/{id}/bookings")
    public ResponseEntity<Booking> bookEventSeat(@PathVariable Long id,
                                                    @Valid @RequestBody BookingRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.bookEvent(id, req));
    }

    @Operation(
            summary = "Cancel a booking",
            description = "Cancels a booking and updates the event seat count accordingly"
    )
    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Get bookings for an event",
            description = "Returns all bookings associated with a specific event"
    )
    @GetMapping("/events/{id}/bookings")
    public List<Booking> getBookings(@PathVariable Long id) {
        return bookingService.getBookingsForEvent(id);
    }

}
