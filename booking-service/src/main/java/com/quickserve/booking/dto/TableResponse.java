package com.quickserve.booking.dto;

import lombok.Data;

@Data
public class TableResponse {
    private Long id;
    private Long restaurantId;
    private String tableNumber;
    private Integer capacity;
    private Boolean available;
    public TableResponse() {
    	
    }
    public TableResponse(Long id, Long restaurantId, String tableNumber, Integer capacity, Boolean available) {
    	this.id = id;
    	this.restaurantId = restaurantId;
    	this.tableNumber = tableNumber;
    	this.capacity = capacity;
    	this.available = available;
    }
    public Long getId() {
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    }
    public Long getRestaurantId() {
    	return restaurantId;
    }
    public void setRestaurantId(Long restaurantId) {
    	this.restaurantId = restaurantId;
    }
    public String getTableNumber() {
    	return tableNumber;
    }
    public void setTableNumber(String tableNumber) {
    	this.tableNumber = tableNumber;
    }
    public int getCapacity() {
    	return capacity;
    }
    public void setCapacity(int capacity) {
    	this.capacity = capacity;
    }
    public boolean getAvailable() {
    	return available;
    }
    public void setAvailable(boolean available) {
    	this.available = available;
    }
}