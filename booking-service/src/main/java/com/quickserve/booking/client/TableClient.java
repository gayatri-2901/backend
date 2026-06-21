package com.quickserve.booking.client;

import com.quickserve.booking.dto.TableResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "TABLE-SERVICE")
public interface TableClient {

    @GetMapping("/tables/{id}")
    TableResponse getTableById(@PathVariable("id") Long id);


    // ✅ ADD THIS BELOW
    @PutMapping("/tables/{id}/availability")
    void updateAvailability(@PathVariable("id") Long id,
                            @RequestParam Boolean available);
}