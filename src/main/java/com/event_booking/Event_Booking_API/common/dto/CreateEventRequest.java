package com.event_booking.Event_Booking_API.common.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class CreateEventRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String location;
    @NotBlank
    private String description;
    @NotNull
    private LocalDateTime startTime;
    @NotNull
    private LocalDateTime endTime;

    private int totalTickets;
}
