package com.quickserve.booking.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingEvent {
    private Long bookingId;
    private String message;
    public BookingEvent() {
    	
    }
    public BookingEvent(Long bookingId, String message) {
    	this.bookingId = bookingId;
    	this.message = message;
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