package com.tsola2002.bookingapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tsola2002.bookingapp.dto.BookingRequest;
import com.tsola2002.bookingapp.entity.Booking;
import com.tsola2002.bookingapp.service.BookingService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(BookingController.class)
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookingService bookingService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void itShouldBookEvent() throws Exception {

        BookingRequest request = BookingRequest.builder()
                .attendeeName("John")
                .attendeeEmail("john@email.com")
                .build();

        Mockito.when(bookingService.bookEvent(Mockito.eq(1L), Mockito.any()))
                .thenReturn(new Booking());

        mockMvc.perform(post("/events/1/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }

    @Test
    void itShouldCancelBooking() throws Exception {

        mockMvc.perform(delete("/bookings/1"))
                .andExpect(status().isOk());

        Mockito.verify(bookingService).cancelBooking(1L);
    }

    @Test
    void itShouldGetBookingsForEvent() throws Exception {

        Mockito.when(bookingService.getBookingsForEvent(1L))
                .thenReturn(List.of(new Booking()));

        mockMvc.perform(get("/events/1/bookings"))
                .andExpect(status().isOk());
    }

    @Test
    void itShouldFailOnInvalidEmail() throws Exception {

        BookingRequest request = BookingRequest.builder()
                .attendeeName("John")
                .attendeeEmail("invalid-email")
                .build();

        mockMvc.perform(post("/events/1/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

}