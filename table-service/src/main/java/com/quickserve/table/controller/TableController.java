package com.quickserve.table.controller;

import com.quickserve.table.entity.DiningTable;
import com.quickserve.table.service.TableService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
@RequiredArgsConstructor
public class TableController {

    private final TableService service;
    public TableController(TableService service) {
    	this.service = service;
    }

    @PostMapping
    public DiningTable create(@RequestBody DiningTable table) {
        return service.create(table);
    }

    @GetMapping
    public List<DiningTable> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public DiningTable getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<DiningTable> getByRestaurantId(@PathVariable Long restaurantId) {
        return service.getByRestaurantId(restaurantId);
    }

    @PutMapping("/{id}")
    public DiningTable update(@PathVariable Long id, @RequestBody DiningTable table) {
        return service.update(id, table);
    }
    
    @PutMapping("/{id}/availability")
    public DiningTable updateAvailability(
            @PathVariable Long id,
            @RequestParam Boolean available) {

        return service.updateAvailability(id, available);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Table deleted successfully";
    }
}