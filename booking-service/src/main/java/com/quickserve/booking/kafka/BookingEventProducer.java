package com.quickserve.booking.kafka;

import com.quickserve.booking.dto.BookingEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingEventProducer {
	private final KafkaTemplate<String, BookingEvent> kafkaTemplate;

	public BookingEventProducer(KafkaTemplate<String, BookingEvent> kafkaTemplate) {
	    this.kafkaTemplate = kafkaTemplate;
	}

    

    public void sendBookingEvent(BookingEvent event) {
        kafkaTemplate.send("booking-events", event);
    }
}