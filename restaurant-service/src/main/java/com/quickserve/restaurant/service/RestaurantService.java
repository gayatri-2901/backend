package com.quickserve.restaurant.service;

import com.quickserve.restaurant.entity.Restaurant;
import com.quickserve.restaurant.repository.RestaurantRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private static final Logger logger = LoggerFactory.getLogger(RestaurantService.class);

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    public Restaurant create(Restaurant restaurant) {
        logger.info("Creating restaurant: {}", restaurant.getName());
        return repository.save(restaurant);
    }

    public List<Restaurant> getAll() {
        logger.info("Fetching all restaurants");
        return repository.findAll();
    }

    public Restaurant getById(Long id) {
        logger.info("Fetching restaurant with id: {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found with id: " + id));
    }

    public Restaurant update(Long id, Restaurant restaurant) {
        logger.info("Updating restaurant with id: {}", id);

        Restaurant existing = getById(id);
        existing.setName(restaurant.getName());
        existing.setLocation(restaurant.getLocation());
        existing.setCuisineType(restaurant.getCuisineType());
        existing.setOpeningTime(restaurant.getOpeningTime());
        existing.setClosingTime(restaurant.getClosingTime());
        existing.setTotalTables(restaurant.getTotalTables());

        return repository.save(existing);
    }

    public void delete(Long id) {
        logger.info("Deleting restaurant with id: {}", id);
        repository.deleteById(id);
    }
}