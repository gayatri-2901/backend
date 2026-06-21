package com.quickserve.booking.service;

import com.quickserve.booking.dto.BookingEvent;
import com.quickserve.booking.client.TableClient;
import com.quickserve.booking.dto.RestaurantResponse;
import com.quickserve.booking.dto.TableResponse;
import com.quickserve.booking.dto.BookingResponse;
import com.quickserve.booking.entity.Booking;
import com.quickserve.booking.kafka.BookingEventProducer;
import com.quickserve.booking.repository.BookingRepository;
import java.time.LocalDate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {
	private static final Logger logger = LoggerFactory.getLogger(BookingService.class);
	
    private final BookingRepository repository;
    private final BookingEventProducer producer;
    private final BookingAsyncService asyncService;
    private final TableClient tableClient;
    public BookingService(
            BookingRepository repository,
            BookingEventProducer producer,
            BookingAsyncService asyncService,
            TableClient tableClient) {

        this.repository = repository;
        this.producer = producer;
        this.asyncService = asyncService;
        this.tableClient = tableClient;
    }

    public Booking create(Booking booking) {

        logger.info("Creating booking for customer {}", booking.getCustomerId());

        // Prevent past date booking
        if (booking.getBookingDate().isBefore(
                LocalDate.now())) {

            throw new RuntimeException(
                    "Cannot book for past dates");
        }

        // Fetch table details
        TableResponse table = asyncService
                .getTableAsync(booking.getTableId())
                .join();

        // Check availability
        if (!table.getAvailable()) {
            throw new RuntimeException("Table already booked");
        }

        booking.setStatus("CONFIRMED");

        Booking saved = repository.save(booking);

        // Mark table unavailable
        tableClient.updateAvailability(
                booking.getTableId(),
                false
        );

        logger.info("Booking confirmed and table marked unavailable");

        return saved;
    }

    public List<Booking> getAll() {
        logger.info("Fetching all bookings");
        return repository.findAll();
    }
    public List<BookingResponse> getAllBookingsWithDetails() {

        return repository.findAll()
                .stream()
                .map(booking -> {

                    RestaurantResponse restaurant =
                            asyncService
                            .getRestaurantAsync(
                                    booking.getRestaurantId()
                            )
                            .join();

                    TableResponse table =
                            asyncService
                            .getTableAsync(
                                    booking.getTableId()
                            )
                            .join();

                    BookingResponse response =
                            new BookingResponse();

                    response.setId(
                            booking.getId()
                    );

                    response.setCustomerId(
                            booking.getCustomerId()
                    );

                    response.setRestaurantName(
                            restaurant.getName()
                    );

                    response.setTableNumber(
                            table.getTableNumber()
                    );

                    response.setBookingDate(
                            booking.getBookingDate().toString()
                    );

                    response.setBookingTime(
                            booking.getBookingTime().toString()
                    );

                    response.setNumberOfGuests(
                            booking.getNumberOfGuests()
                    );

                    response.setStatus(
                            booking.getStatus()
                    );

                    return response;

                })
                .toList();
    }

    public Booking getById(Long id) {
        logger.info("Fetching booking {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking update(Long id, Booking booking) {
        logger.info("Updating booking {}", id);

        Booking existing = getById(id);
        existing.setCustomerId(booking.getCustomerId());
        existing.setRestaurantId(booking.getRestaurantId());
        existing.setTableId(booking.getTableId());
        existing.setBookingDate(booking.getBookingDate());
        existing.setBookingTime(booking.getBookingTime());
        existing.setNumberOfGuests(booking.getNumberOfGuests());
        existing.setStatus(booking.getStatus());

        return repository.save(existing);
    }
    public void completeBooking(Long id) {

        Booking booking = getById(id);

        booking.setStatus("COMPLETED");

        repository.save(booking);

        tableClient.updateAvailability(
                booking.getTableId(),
                true
        );
    }

    public void cancel(Long id) {

        logger.info("Cancelling booking {}", id);

        Booking booking = getById(id);

        booking.setStatus("CANCELLED");

        repository.save(booking);

        // Make table available again
        tableClient.updateAvailability(
                booking.getTableId(),
                true
        );

        logger.info("Table is available again");
    }

    public String fetchBookingContext(Long restaurantId, Long tableId) throws Exception {
        CompletableFuture<RestaurantResponse> restaurantFuture =
                asyncService.getRestaurantAsync(restaurantId);

        CompletableFuture<TableResponse> tableFuture =
                asyncService.getTableAsync(tableId);

        CompletableFuture.allOf(restaurantFuture, tableFuture).join();

        RestaurantResponse restaurant = restaurantFuture.get();
        TableResponse table = tableFuture.get();

        return "Restaurant: " + restaurant.getName() +
                ", Location: " + restaurant.getLocation() +
                " | Table Number: " + table.getTableNumber() +
                ", Capacity: " + table.getCapacity();
    }
    public Booking markAsPaid(Long id) {

        Booking booking = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));

        booking.setStatus("PAID");

        return repository.save(booking);
    }
}