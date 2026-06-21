package com.quickserve.booking.controller;

import com.quickserve.booking.entity.Booking;
import com.quickserve.booking.service.BookingService;
import com.quickserve.booking.dto.BookingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;
    public BookingController(BookingService service) {
    	this.service = service;
    }

    @PostMapping
    public Booking create(@RequestBody Booking booking) {
        return service.create(booking);
    }

    @GetMapping
    public List<BookingResponse> getAll() {
        return service.getAllBookingsWithDetails();
    }

    @GetMapping("/{id}")
    public Booking getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Booking update(@PathVariable Long id, @RequestBody Booking booking) {
        return service.update(id, booking);
    }

    @PutMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id) {
        service.cancel(id);
        return "Booking cancelled successfully";
    }

    @GetMapping("/context")
    public String getBookingContext(@RequestParam Long restaurantId,
                                    @RequestParam Long tableId) throws Exception {
        return service.fetchBookingContext(restaurantId, tableId);
    }
    @PutMapping("/complete/{id}")
    public String completeBooking(@PathVariable Long id) {

        service.completeBooking(id);

        return "Booking completed";
    }
    @PutMapping("/pay/{id}")
    public String markAsPaid(
            @PathVariable Long id) {

        service.markAsPaid(id);

        return "Booking Paid Successfully";
    }
}