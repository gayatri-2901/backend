package com.quickserve.table.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dining_tables")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiningTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long restaurantId;
    private String restaurant;
    private String tableNumber;
    private Integer capacity;
    private Boolean available = true;
    public DiningTable() {
    	
    }
    public DiningTable(Long id, Long restaurantId,  String restaurant, String tableNumber, Integer capacity, Boolean available) {
    	this.id = id;
    	this.restaurantId = restaurantId;
    	this.restaurant = restaurant;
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
    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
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