package com.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.hotel.entity.Food;
import com.hotel.entity.Hotel;
import com.hotel.repository.FoodRepository;
import com.hotel.repository.HotelRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodService {

    private final FoodRepository foodRepository;
    private final HotelRepository hotelRepository;

    // Add Food to Hotel
    public Food addFood(Integer hotelId, Food food) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        food.setHotel(hotel);

        return FoodRepository.save(food);
    }

    // Get All Food Items
    public List<Food> getAllFood() {
        return FoodRepository.findAll();
    }

    // Get Food By ID
    public Food getFoodById(Integer id) {
        return FoodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));
    }

    // Update Food
    public Food updateFood(Integer id, Food updatedFood) {
        Food food = getFoodById(id);

        food.setName(updatedFood.getName());
        food.setPrice(updatedFood.getPrice());

        return FoodRepository.save(food);
    }

    // Delete Food
    public void deleteFood(Integer id) {
        FoodRepository.deleteById(id);
    }
}
