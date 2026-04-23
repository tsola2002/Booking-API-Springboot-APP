package com.tsola2002.bookingapp.controller;

import com.tsola2002.bookingapp.dto.EventRequest;
import com.tsola2002.bookingapp.entity.Event;
import com.tsola2002.bookingapp.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<Event> createEvent(@Valid @RequestBody EventRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(eventService.createEvent(req));
    }

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public Event get(@PathVariable Long id) {
        return eventService.getEventById(id);
    }



    
}
