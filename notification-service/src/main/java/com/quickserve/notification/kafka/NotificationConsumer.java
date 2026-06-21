package com.quickserve.notification.kafka;

import com.quickserve.notification.dto.BookingEvent;
import com.quickserve.notification.entity.Notification;
import com.quickserve.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service

@Slf4j
public class NotificationConsumer {

    private final NotificationRepository repository;
    public NotificationConsumer(NotificationRepository repository) {
    	this.repository = repository;
    }
    private static final Logger logger = LoggerFactory.getLogger(NotificationConsumer.class);

    @KafkaListener(topics = "booking-events", groupId = "quickserve-group")
    public void consume(BookingEvent event) {
        logger.info("Received booking event: {}", event);

        Notification notification = new Notification();
        notification.setBookingId(event.getBookingId());
        notification.setMessage(event.getMessage());

        repository.save(notification);
    }
}