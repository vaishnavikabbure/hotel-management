package com.booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.hotel.entity.Hotel;
import com.hotel.service.HotelService;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService HotelService = new HotelService();

    // Create Hotel
    @PostMapping
    public Hotel createHotel(@RequestBody Hotel hotel) {
        return HotelService.saveHotel(hotel);
    }

    // Get All Hotels
    @GetMapping
    public List<Hotel> getAllHotels() {
        return HotelService.getAllHotels();
    }

    // Get Hotel By ID
    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable Integer id) {
        return HotelService.getHotelById(id);
    }

    // Update Hotel
    @PutMapping("/{id}")
    public Hotel updateHotel(@PathVariable Integer id,
                             @RequestBody Hotel hotel) {

        Hotel existingHotel = HotelService.getHotelById(id);
      
        return HotelService.saveHotel(existingHotel);
    }

    // Delete Hotel
    @DeleteMapping("/{id}")
    public String deleteHotel(@PathVariable Integer id) {
        HotelService.deleteHotel(id);
        return "Hotel deleted successfully";
    }
}
