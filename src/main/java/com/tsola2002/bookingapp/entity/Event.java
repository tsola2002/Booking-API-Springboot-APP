package com.tsola2002.bookingapp.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Event entity representing an event in the system")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(description = "Title of the event")
    private String title;

    @Schema(description = "Description of the event")
    private String description;

    @Schema(description = "The Date of the event")
    private LocalDateTime date;

    @Schema(description = "venue of the event")
    private String venue;

    @Schema(description = "Total number of seats", example = "100")
    private int totalSeats;

    @Schema(description = "Current number of booked seats", example = "10")
    private int bookedSeats = 0;

    private EventStatus status;
}
