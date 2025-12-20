package com.event_booking.Event_Booking_API.event;

import com.event_booking.Event_Booking_API.common.dto.CreateEventRequest;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
@Service
@AllArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventInventoryRepository inventoryRepository;

    @PreAuthorize("hasRole('ADMIN')")
    @Transactional
    public void createEvent(CreateEventRequest request) {

        // Create event
        Event event = new Event();
        event.setName(request.getName());
        event.setLocation(request.getLocation());
        event.setDescription(request.getDescription());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setStatus(EventStatus.ACTIVE);
        event.setCreatedAt(LocalDateTime.now());

        eventRepository.save(event);

        // Create inventory (tied to event)
        EventInventory inventory = new EventInventory();
        inventory.setEvent(event);
        inventory.setTotalTickets(request.getTotalTickets());
        inventory.setRemainingTickets(request.getTotalTickets());

        inventoryRepository.save(inventory);
    }
}
