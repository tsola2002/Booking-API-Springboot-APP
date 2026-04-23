package com.tsola2002.bookingapp.service;

import com.tsola2002.bookingapp.dto.BookingRequest;
import com.tsola2002.bookingapp.entity.Event;
import com.tsola2002.bookingapp.entity.EventStatus;
import com.tsola2002.bookingapp.exception.BadRequestException;
import com.tsola2002.bookingapp.repository.BookingRepository;
import com.tsola2002.bookingapp.repository.EventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void shouldThrowWhenEventIsClosed() {

        Event event = Event.builder()
                .status(EventStatus.CLOSED)
                .build();

        Mockito.when(eventRepository.findById(1L)).thenReturn(Optional.of(event));

        BookingRequest req = new BookingRequest("John", "john@email.com");

        assertThrows(BadRequestException.class,
                () -> bookingService.bookEvent(1L, req));
    }

    @Test
    void itShouldThrowErrorWhenEventIsFull() {

        Event event = Event.builder()
                .status(EventStatus.OPEN)
                .totalSeats(1)
                .bookedSeats(1)
                .build();

        Mockito.when(eventRepository.findById(1L)).thenReturn(Optional.of(event));

        BookingRequest req = new BookingRequest("John", "john@email.com");

        assertThrows(BadRequestException.class,
                () -> bookingService.bookEvent(1L, req));
    }

    @Test
    void itShouldThrowErrorOnDuplicateBooking() {

        Event event = Event.builder()
                .status(EventStatus.OPEN)
                .totalSeats(10)
                .bookedSeats(1)
                .build();

        Mockito.when(eventRepository.findById(1L)).thenReturn(Optional.of(event));
        Mockito.when(bookingRepository.existsByEventIdAndAttendeeEmail(1L, "john@email.com"))
                .thenReturn(true);

        BookingRequest req = new BookingRequest("John", "john@email.com");

        assertThrows(BadRequestException.class,
                () -> bookingService.bookEvent(1L, req));
    }

}