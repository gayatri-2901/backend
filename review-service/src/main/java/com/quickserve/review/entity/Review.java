package com.quickserve.review.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long restaurantId;
    private Long customerId;
    private Integer rating;
    private String comment;
    public Review() {
    	
    }
    public Review(Long restaurantId, Long customerId, Integer rating, String comment) {
    	this.restaurantId = restaurantId;
    	this.customerId = customerId;
    	this.rating = rating;
    	this.comment = comment;
    }
    public Long getRestaurantId() {
    	return restaurantId;
    }
    public void setRestaurantId(Long restaurantId) {
    	this.restaurantId = restaurantId;
    }
    public Long getCustomerId() {
    	return customerId;
    }
    public void setCustomerId(Long customerId) {
    	this.customerId = customerId;
    }
    public int getRating() {
    	return rating;
    }
    public void setRating(int rating) {
    	this.rating = rating;
    }
    public String getComment() {
    	return comment;
    }
    public void setComment(String comment) {
    	this.comment = comment;
    }
}