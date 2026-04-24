package com.tsola2002.bookingapp.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request payload for booking an event")
public class BookingRequest {

    @NotBlank
    @Schema(description = "Name of the attendee", example = "John Doe")
    private String attendeeName;

    @Email
    @Schema(description = "Email of the attendee", example = "john@email.com")
    private String attendeeEmail;
}
