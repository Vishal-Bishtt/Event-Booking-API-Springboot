package com.event_booking.Event_Booking_API.event;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "event_inventory")
public class EventInventory {
    @Id
    private Long eventId;
    @OneToOne
    @MapsId
    @JoinColumn(name="eventId")
    private Event event;
    @Column(nullable = false)
    private int totalTickets;
    @Column(nullable = false)
    private int remainingTickets;
}
