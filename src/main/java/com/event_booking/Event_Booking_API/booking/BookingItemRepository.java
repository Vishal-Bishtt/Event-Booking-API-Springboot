package com.event_booking.Event_Booking_API.booking;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingItemRepository extends JpaRepository<BookingItemRepository, Long> {
    List<BookingItem> findByEventId(Long eventId);
}
