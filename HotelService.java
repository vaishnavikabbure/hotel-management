package com.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.hotel.entity.Hotel;
import com.hotel.repository.HotelRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository HotelRepository = null;

    public Hotel saveHotel(Hotel hotel) {
        return HotelRepository.save(hotel);
    }

    public List<Hotel> getAllHotels() {
        return HotelRepository.findAll();
    }

    public Hotel getHotelById(Integer id) {
        return HotelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public void deleteHotel(Integer id) {
        HotelRepository.deleteById(id);
    }
}
