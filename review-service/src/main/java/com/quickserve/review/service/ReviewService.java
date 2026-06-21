package com.quickserve.review.service;

import com.quickserve.review.entity.Review;
import com.quickserve.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReviewService {
	private static final Logger logger = LoggerFactory.getLogger(ReviewService.class);

    private final ReviewRepository repository;
    public ReviewService(ReviewRepository repository) {
    	this.repository = repository;
    }

    

    public Review create(Review review) {
        logger.info("Creating review for restaurant {}", review.getRestaurantId());
        return repository.save(review);
    }

    public List<Review> getAll() {
        logger.info("Fetching all reviews");
        return repository.findAll();
    }

    public Review getById(Long id) {
        logger.info("Fetching review {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
    }

    public List<Review> getByRestaurantId(Long restaurantId) {
        logger.info("Fetching reviews for restaurant {}", restaurantId);
        return repository.findByRestaurantId(restaurantId);
    }

    public Review update(Long id, Review review) {
        logger.info("Updating review {}", id);

        Review existing = getById(id);
        existing.setRestaurantId(review.getRestaurantId());
        existing.setCustomerId(review.getCustomerId());
        existing.setRating(review.getRating());
        existing.setComment(review.getComment());

        return repository.save(existing);
    }

    public void delete(Long id) {
        logger.info("Deleting review {}", id);
        repository.deleteById(id);
    }
}