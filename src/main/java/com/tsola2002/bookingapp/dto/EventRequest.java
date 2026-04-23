package com.tsola2002.bookingapp.dto;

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
public class EventRequest {
    @NotBlank
    private String title;

    private String description;

    @Future
    private LocalDateTime date;

    @NotBlank
    private String venue;

    @Min(1)
    private int totalSeats;
}
