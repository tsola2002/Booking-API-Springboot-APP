package com.tsola2002.bookingapp.service;

import com.tsola2002.bookingapp.dto.EventRequest;
import com.tsola2002.bookingapp.entity.Event;
import com.tsola2002.bookingapp.exception.NotFoundException;
import com.tsola2002.bookingapp.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event createEvent(EventRequest req) {

        Event event = new Event();
        event.setTitle(req.getTitle());
        event.setDescription(req.getDescription());
        event.setDate(req.getDate());
        event.setVenue(req.getVenue());
        event.setTotalSeats(req.getTotalSeats());

        return eventRepository.save(event);
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Event not found"));
    }
}
