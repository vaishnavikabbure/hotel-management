package com.booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.guest.entity.Guest;
import com.guest.service.GuestService;
import java.util.List;

@RestController
@RequestMapping("/api/guests")
@RequiredArgsConstructor
public class GuestController {

    private final com.booking.service.GuestService guestService;

    // Create Guest
    @PostMapping
    public Guest createGuest(@RequestBody Guest guest) {
        return GuestService.saveGuest(guest);
    }

    // Get All Guests
    @GetMapping
    public List<Guest> getAllGuests() {
        return GuestService.getAllGuests();
    }

    // Get Guest By ID
    @GetMapping("/{id}")
    public Guest getGuestById(@PathVariable Integer id) {
        return GuestService.getGuestById(id);
    }

    // Update Guest
    @PutMapping("/{id}")
    public Guest updateGuest(@PathVariable Integer id,
                             @RequestBody Guest guest) {
        return GuestService.updateGuest(id, guest);
    }

    // Delete Guest
    @DeleteMapping("/{id}")
    public String deleteGuest(@PathVariable Integer id) {
        GuestService.deleteGuest(id);
        return "Guest deleted successfully";
    }
}

