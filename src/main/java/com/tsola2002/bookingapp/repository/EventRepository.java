package com.tsola2002.bookingapp.repository;

import com.tsola2002.bookingapp.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
