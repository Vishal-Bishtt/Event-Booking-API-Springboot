package com.event_booking.Event_Booking_API.event;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventInventoryReprository extends JpaRepository<EventInventory, Long> {
}
