package com.quickserve.booking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;
    private Long restaurantId;
    private Long tableId;
    private LocalDate bookingDate;
    private LocalTime bookingTime;
    private Integer numberOfGuests;
    private String status;
    public Booking() {
    	
    }
    public Booking(Long id, Long customerId, Long restaurantId, Long tableId, LocalDate bookingDate, LocalTime bookingTime, Integer numberOfGuests, String status) {
    	this.id = id;
    	this.customerId = customerId;
    	this.restaurantId = restaurantId;
    	this.tableId = tableId;
    	this.bookingDate = bookingDate;
    	this.bookingTime = bookingTime;
    	this.numberOfGuests = numberOfGuests;
    	this.status = status;
    }
    public Long getId() {
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    }
    public Long getCustomerId() {
    	return customerId;
    }
    public void setCustomerId(Long customerId) {
    	this.customerId = customerId;
    }
    public Long getRestaurantId() {
    	return restaurantId;
    }
    public void setRestaurantId(Long restaurantId) {
    	this.restaurantId = restaurantId;
    }
    public Long getTableId() {
    	return tableId;
    }
    public void setTableId(Long tableId) {
    	this.tableId = tableId;
    }
    public LocalDate getBookingDate() {
    	return bookingDate;
    }
    public void setBookingDate(LocalDate bookingDate) {
    	this.bookingDate = bookingDate;
    }
    public LocalTime getBookingTime() {
    	return bookingTime;
    }
    public void setBookingTime(LocalTime bookingTime) {
    	this.bookingTime = bookingTime;
    }
    public int getNumberOfGuests() {
    	return numberOfGuests;
    }
    public void setNumberOfGuests(int numberOfGuests) {
    	this.numberOfGuests = numberOfGuests;
    }
    public String getStatus() {
    	return status;
    }
    public void setStatus(String status) {
    	this.status = status;
    }
}