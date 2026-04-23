package com.tsola2002.bookingapp.service;

import com.tsola2002.bookingapp.dto.BookingRequest;
import com.tsola2002.bookingapp.entity.Booking;
import com.tsola2002.bookingapp.entity.Event;
import com.tsola2002.bookingapp.entity.EventStatus;
import com.tsola2002.bookingapp.exception.BadRequestException;
import com.tsola2002.bookingapp.exception.NotFoundException;
import com.tsola2002.bookingapp.repository.BookingRepository;
import com.tsola2002.bookingapp.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventRepository eventRepository;

    public Booking bookEvent(Long eventId, BookingRequest req) {

        // FIND THE EVENT ON WHICH THE BOOKING WILL BE MADE
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new NotFoundException("Event not found"));

        // RULE 1: CHECK THAT THE STATUS OF THE EVENT IS OPEN
        if (event.getStatus() == EventStatus.CLOSED) {
            throw new BadRequestException("Event is closed");
        }

        // RULE 2: CHECK THAT THE EVENT IS NOT FULLY BOOKED
        if (event.getBookedSeats() >= event.getTotalSeats()) {
            throw new BadRequestException("Event is fully booked");
        }

        // RULE 3: CHECK THAT THERE ARE NO DUPLICATE EVENT BOOKINGS
        boolean exists = bookingRepository
                .existsByEventIdAndAttendeeEmail(eventId, req.getAttendeeEmail());

        if (exists) {
            throw new BadRequestException("You already booked this event");
        }

        // CREATE A NEW BOOKING
        Booking booking = new Booking();
        booking.setEventId(eventId);
        booking.setAttendeeName(req.getAttendeeName());
        booking.setAttendeeEmail(req.getAttendeeEmail());
        booking.setBookedAt(LocalDateTime.now());

        // UPDATE THE NUMBER OF BOOKED SEATS BY INCREMENTING IT BY 1
        event.setBookedSeats(event.getBookedSeats() + 1);

        // CLOSE THE EVENT WHEN THE SEATS ARE FULLY BOOKED
        if (event.getBookedSeats() >= event.getTotalSeats()) {
            event.setStatus(EventStatus.CLOSED);
        }

        // SAVE EVERYTHING AND RETURN THE BOOKING
        eventRepository.save(event);
        return bookingRepository.save(booking);

    }

    public List<Booking> getBookingsForEvent(Long eventId) {

        // CHECK IF THE EVENT ALREADY EXISTS SO THAT THE BOOKINGS FOR THAT EVENT
        // CAN BE RETRIEVED
        if (!eventRepository.existsById(eventId)) {
            throw new NotFoundException("Event not found");
        }

        return bookingRepository.findByEventId(eventId);
    }
}
