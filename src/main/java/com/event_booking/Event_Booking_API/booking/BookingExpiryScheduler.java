package com.event_booking.Event_Booking_API.booking;
import com.event_booking.Event_Booking_API.booking.BookingItem;
import com.event_booking.Event_Booking_API.booking.BookingItemRepository;
import com.event_booking.Event_Booking_API.event.EventInventory;
import com.event_booking.Event_Booking_API.event.EventInventoryRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class BookingExpiryScheduler {
    private final BookingRepository bookingRepository;
    private final BookingItemRepository bookingItemRepository;
    private final EventInventoryRepository eventInventoryRepository;
    @Scheduled(fixedDelay = 60000)//1min
    @Transactional
    public void expirePendingBookings(){
        LocalDateTime now = LocalDateTime.now();

        List<Booking> expiredBookings = bookingRepository.findByStatusAndExpiresAtBefore(
                BookingStatus.PENDING,
                now
        );
        for(Booking booking: expiredBookings){
            List<BookingItem> items =
                    bookingItemRepository.findAllByBooking_Id(booking.getId());

            for (BookingItem item: items){
                EventInventory inventory =
                        eventInventoryRepository.findById(
                                item.getEvent().getId()
                        ).orElseThrow();
                inventory.setRemainingTickets(
                        inventory.getRemainingTickets() + item.getTicketCount()
                );

                eventInventoryRepository.save(inventory);
            }
            booking.setStatus(BookingStatus.EXPIRED);
            bookingRepository.save(booking);
        }
    }
}
