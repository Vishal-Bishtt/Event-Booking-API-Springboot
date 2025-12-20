package com.event_booking.Event_Booking_API.common.dto;

import lombok.Data;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
@Data
public class CreateBookingRequest {
    @NotNull
    private  Long eventId;
    @Min(1)
    private Integer ticketCount;
}
