package com.event_booking.Event_Booking_API.booking;

import com.event_booking.Event_Booking_API.common.dto.BookingResponse;
import com.event_booking.Event_Booking_API.common.dto.CreateBookingRequest;
import com.event_booking.Event_Booking_API.common.dto.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody CreateBookingRequest request,
            @AuthenticationPrincipal UserPrincipal userPrincipal
            ){
        Booking booking = bookingService.createBooking(
                userPrincipal.getUserId(),
                request.getEventId(),
                request.getTicketCount()
        );
        BookingResponse response = new BookingResponse(
                booking.getId(),
                booking.getStatus().name(),
                booking.getExpireAt()
        );
        return ResponseEntity.ok(response);
    }
}
