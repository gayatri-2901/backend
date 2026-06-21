package com.quickserve.booking.dto;

import lombok.Data;

@Data
public class RestaurantResponse {
    private Long id;
    private String name;
    private String location;
    private String cuisineType;
    private String openingTime;
    private String closingTime;
    private Integer totalTables;
    public RestaurantResponse() {
    	
    }
    public RestaurantResponse(Long id, String name, String location, String cuisineType, String openingTime, String closingTime, Integer totalTables) {
    	this.id = id;
    	this.name = name;
    	this.location = location;
    	this.cuisineType = cuisineType;
    	this.openingTime = openingTime;
    	this.closingTime = closingTime;
    	this.totalTables = totalTables;
    }
    public Long getId() {
    	return id;
    }
    public void setId(Long id) {
    	this.id = id;
    }
    public String getName() {
    	return name;
    }
     public void setName(String name) {
    	 this.name = name;
     }
     public String getLocation() {
    	 return location;
     }
     public void setLocation(String location) {
    	 this.location = location;
     }
     public String getCuisineType() {
    	 return cuisineType;
     }
     public void setCuisineType(String cuisineType) {
    	 this.cuisineType = cuisineType;
     }
     public String getOpeningTime() {
    	 return openingTime;
     }
     public void setOpeningTime(String openingTime) {
    	 this.openingTime = openingTime;
     }
     public String getClosingTime() {
    	 return closingTime;
     }
     public void setClosingTime(String closingTime) {
    	 this.closingTime = closingTime;
     }
     public int getTotalTables() {
    	 return totalTables;
     }
     public void setTotalTables(int totalTables) {
    	 this.totalTables = totalTables;
     }
}