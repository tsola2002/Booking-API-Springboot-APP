package com.tsola2002.bookingapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookingRequest {
    @NotBlank
    private String attendeeName;

    @Email
    private String attendeeEmail;
}
