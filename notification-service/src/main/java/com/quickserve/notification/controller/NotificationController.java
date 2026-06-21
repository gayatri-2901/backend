package com.quickserve.notification.controller;

import com.quickserve.notification.entity.Notification;
import com.quickserve.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")

public class NotificationController {

    private final NotificationService service;
    public NotificationController(NotificationService service) {
    	this.service = service;
    }
    @PostMapping
    public Notification createNotification(@RequestBody Notification notification) {
    	return service.save(notification);
    }

    @GetMapping
    public List<Notification> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Notification getById(@PathVariable Long id) {
        return service.getById(id);
    }
}