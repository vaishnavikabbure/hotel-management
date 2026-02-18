package com.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.guest.entity.Guest;
import com.guest.repository.GuestRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestRepository guestRepository;

    // Create Guest
    public Guest saveGuest(Guest guest) {
        return GuestRepository.save(guest);
    }

    // Get All Guests
    public List<Guest> getAllGuests() {
        return GuestRepository.findAll();
    }

    // Get Guest By ID
    public Guest getGuestById(Integer id) {
        return GuestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guest not found with id: " + id));
    }

    // Update Guest
    public Guest updateGuest(Integer id, Guest updatedGuest) {
        Guest guest = getGuestById(id);

        guest.setName(updatedGuest.getName());
        guest.setEmail(updatedGuest.getEmail());
        guest.setPhone(updatedGuest.getPhone());

        return GuestRepository.save(guest);
    }

    // Delete Guest
    public void deleteGuest(Integer id) {
        GuestRepository.deleteById(id);
    }
}
