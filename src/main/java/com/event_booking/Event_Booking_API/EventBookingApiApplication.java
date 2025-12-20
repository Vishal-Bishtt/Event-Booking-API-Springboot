package com.event_booking.Event_Booking_API;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EventBookingApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventBookingApiApplication.class, args);
	}

}
