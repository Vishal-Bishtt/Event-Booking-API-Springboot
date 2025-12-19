package com.event_booking.Event_Booking_API.booking;

import com.event_booking.Event_Booking_API.event.Event;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "booking_items")
public class BookingItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false)
    @JoinColumn(name = "booking_id")
    private Booking booking;
    @ManyToOne(optional = false)
    @JoinColumn(name = "event_id")
    private Event event;
    @Column(nullable = false)
    private int ticketCount;
}
