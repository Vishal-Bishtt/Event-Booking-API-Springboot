package com.event_booking.Event_Booking_API.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BookingItemRepository extends JpaRepository<BookingItem, Long> {
    List<BookingItem> findByEventId(Long eventId);
    List<BookingItem> findAllByBooking_Id(Long bookingId);
}
