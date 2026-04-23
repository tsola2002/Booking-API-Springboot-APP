package com.tsola2002.bookingapp.controller;

import com.tsola2002.bookingapp.dto.BookingRequest;
import com.tsola2002.bookingapp.entity.Booking;
import com.tsola2002.bookingapp.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/events/{id}/bookings")
    public ResponseEntity<Booking> bookEventSeat(@PathVariable Long id,
                                                    @Valid @RequestBody BookingRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.bookEvent(id, req));
    }

    @DeleteMapping("/bookings/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/events/{id}/bookings")
    public List<Booking> get(@PathVariable Long id) {
        return bookingService.getBookingsForEvent(id);
    }

}
