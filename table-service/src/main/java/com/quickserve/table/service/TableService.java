package com.quickserve.table.service;
import com.quickserve.table.repository.TableRepository;
import com.quickserve.table.entity.DiningTable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TableService {
	private static final Logger logger = LoggerFactory.getLogger(TableService.class);

    private final TableRepository repository;
    public TableService(TableRepository repository) {
    	this.repository = repository;
    }

    public DiningTable create(DiningTable table) {
        logger.info("Creating table {}", table.getTableNumber());
        return repository.save(table);
    }

    public List<DiningTable> getAll() {
        logger.info("Fetching all tables");
        return repository.findAll();
    }

    public DiningTable getById(Long id) {
        logger.info("Fetching table with id {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Table not found"));
    }

    public List<DiningTable> getByRestaurantId(Long restaurantId) {
        logger.info("Fetching tables for restaurant {}", restaurantId);
        return repository.findByRestaurantId(restaurantId);
    }

    public DiningTable update(Long id, DiningTable table) {
        logger.info("Updating table {}", id);

        DiningTable existing = getById(id);
        existing.setRestaurantId(table.getRestaurantId());
        existing.setTableNumber(table.getTableNumber());
        existing.setCapacity(table.getCapacity());
        existing.setAvailable(table.getAvailable());

        return repository.save(existing);
    }
    public DiningTable updateAvailability(Long id, Boolean available) {

        logger.info("Updating availability for table {}", id);

        DiningTable table = getById(id);

        table.setAvailable(available);

        return repository.save(table);
    }

    public void delete(Long id) {
        logger.info("Deleting table {}", id);
        repository.deleteById(id);
    }
}