package com.tsola2002.bookingapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tsola2002.bookingapp.dto.EventRequest;
import com.tsola2002.bookingapp.entity.Event;
import com.tsola2002.bookingapp.service.EventService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService eventService;

    @Autowired
    private ObjectMapper objectMapper;



    @Test
    void itShouldCreateEvent() throws Exception {

        EventRequest request = EventRequest.builder()
                .title("Tech Conference")
                .description("Desc")
                .venue("Lagos")
                .date(LocalDateTime.now().plusDays(1))
                .totalSeats(100)
                .build();

        Event event = Event.builder().id(1L).title("Tech Conference").build();

        Mockito.when(eventService.createEvent(Mockito.any())).thenReturn(event);

        mockMvc.perform(post("/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());
    }


    @Test
    void itShouldReturnAllEvents() throws Exception {
        Event event = Event.builder()
                .id(1L)
                .title("Tech Conference")
                .build();

        Mockito.when(eventService.getAllEvents())
                .thenReturn(List.of(event));

        mockMvc.perform(get("/events"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnEventById() throws Exception {
        Mockito.when(eventService.getEventById(1L)).thenReturn(new Event());

        mockMvc.perform(get("/events/1"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldFailWhenDateIsPast() throws Exception {

        EventRequest request = EventRequest.builder()
                .title("Event")
                .venue("Lagos")
                .date(LocalDateTime.now().minusDays(1))
                .totalSeats(10)
                .build();

        mockMvc.perform(post("/events")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }


}