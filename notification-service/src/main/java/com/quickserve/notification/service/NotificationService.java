package com.quickserve.notification.service;

import com.quickserve.notification.entity.Notification;
import com.quickserve.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class NotificationService {
	private final NotificationRepository repository;

	public NotificationService(NotificationRepository repository) {
	    this.repository = repository;
	}
	public Notification save(Notification notification) {
		return repository.save(notification);
	}

    

    public List<Notification> getAll() {
        return repository.findAll();
    }

    public Notification getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
    }
}