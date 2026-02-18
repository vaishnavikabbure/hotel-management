package com.booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.booking.entity.Booking;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingController BookingService = new BookingController();

    // Create Booking
    @PostMapping("/guest/{guestId}/room/{roomId}")
    public Booking createBooking(@PathVariable Integer guestId,
                                 @PathVariable Integer roomId,
                                 @RequestBody Booking booking) {

        return BookingService.createBooking(guestId, roomId, booking);
    }

    // Cancel Booking
    @PutMapping("/{bookingId}/cancel")
    public String cancelBooking(@PathVariable Integer bookingId) {

        BookingService.cancelBooking(bookingId);
        return "Booking cancelled successfully";
    }

    // Get All Bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return BookingService.getAllBookings();
    }

    // Get Booking By ID
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Integer id) {
        return BookingService.getBookingById(id);
    }

    // Delete Booking
    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Integer id) {
        BookingService.deleteBooking(id);
        return "Booking deleted successfully";
    }
}
