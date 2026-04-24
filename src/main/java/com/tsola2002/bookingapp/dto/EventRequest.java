package com.tsola2002.bookingapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request payload for creating an event")
public class EventRequest {

    @Schema(description = "Title of the event", example = "Tech Conference")
    @NotBlank
    private String title;

    @Schema(description = "Description of the event", example = "Annual tech meetup")
    private String description;

    @Future
    @Schema(description = "Event date and time", example = "2026-05-01T10:00:00")
    private LocalDateTime date;

    @NotBlank
    @Schema(description = "Event location", example = "Lagos")
    private String venue;

    @Min(1)
    @Schema(description = "Total number of seats available", example = "100")
    private int totalSeats;
}
