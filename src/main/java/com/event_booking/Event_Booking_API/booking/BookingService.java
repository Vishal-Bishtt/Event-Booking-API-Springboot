package com.event_booking.Event_Booking_API.booking;

import com.event_booking.Event_Booking_API.event.*;
import com.event_booking.Event_Booking_API.user.User;
import com.event_booking.Event_Booking_API.user.UserRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Data
@Service
public class BookingService {
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final EventInventoryRepository inventoryReprository;
    private final BookingRepository bookingRepository;
    private final BookingItemRepository bookingItemRepository;
    @Transactional
    public Booking createBooking(Long userId, Long eventId, int ticketCount){
        //validating user
        User user = userRepository.findById(userId).orElseThrow(()->new IllegalArgumentException("User not found"));
        //validating event
        Event event = eventRepository.findById(eventId).orElseThrow(()->new IllegalArgumentException("Event not found"));
        if (event.getStatus()!= EventStatus.ACTIVE){
            throw new IllegalArgumentException("Event is not active");
        }
        //fetch inventory
        EventInventory inventory = inventoryReprository.findById(eventId).orElseThrow(()->new IllegalArgumentException("Inventory not found"));
        //Check availability
        if(inventory.getRemainingTickets()<ticketCount){
            throw new IllegalArgumentException("Not enough tickets available");
        }
        //reducing inventory
        inventory.setRemainingTickets(inventory.getRemainingTickets()-ticketCount);
        //updating
        inventoryReprository.save(inventory);
        //creating booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
        booking.setExpireAt(LocalDateTime.now().plusMinutes(5));
        //creating booking items
        BookingItem item= new BookingItem();
        item.setBooking(booking);
        item.setEvent(event);
        item.setTicketCount(ticketCount);
        bookingItemRepository.save(item);
        return booking;
    }
}
