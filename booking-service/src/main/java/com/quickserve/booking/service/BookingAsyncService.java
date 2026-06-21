package com.quickserve.booking.service;

import com.quickserve.booking.client.RestaurantClient;
import com.quickserve.booking.client.TableClient;
import com.quickserve.booking.dto.RestaurantResponse;
import com.quickserve.booking.dto.TableResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class BookingAsyncService {
	private final RestaurantClient restaurantClient;
	private final TableClient tableClient;

	public BookingAsyncService(RestaurantClient restaurantClient, TableClient tableClient) {
	    this.restaurantClient = restaurantClient;
	    this.tableClient = tableClient;
	}


    @Async
    public CompletableFuture<RestaurantResponse> getRestaurantAsync(Long restaurantId) {
        return CompletableFuture.completedFuture(
                restaurantClient.getRestaurantById(restaurantId)
        );
    }

    @Async
    public CompletableFuture<TableResponse> getTableAsync(Long tableId) {
        return CompletableFuture.completedFuture(
                tableClient.getTableById(tableId)
        );
    }
}