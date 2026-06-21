package com.quickserve.notification.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notifications")
@Getter
@Setter
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;
    private String message;
    public Notification() {
    	
    }
    public Notification(Long id, Long bookingId, String message) {
    	this.id = id;
    	this.bookingId = bookingId;
    	this.message = message;
    }
    public Long getId() {
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    }
    public Long getBookingId() {
    	return bookingId;
    }
    public void setBookingId(Long bookingId) {
    	this.bookingId = bookingId;
    }
    public String getMessage() {
    	return message;
    }
    public void setMessage(String message) {
    	this.message = message;
    }
}