package com.tsola2002.bookingapp.repository;

import com.tsola2002.bookingapp.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    boolean existsByEventIdAndAttendeeEmail(Long eventId, String email);

    List<Booking> findByEventId(Long eventId);
}
