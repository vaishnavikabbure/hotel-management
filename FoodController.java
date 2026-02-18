package com.booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.booking.entity.Food;
import com.booking.service.FoodService;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService FoodService = new FoodService();

    @PostMapping("/hotel/{hotelId}")
    public Food addFood(@PathVariable Integer hotelId,
                        @RequestBody Food food) {
        return FoodService.addFood(hotelId, food);
    }

    @GetMapping
    public List<Food> getAllFood() {
        return FoodService.getAllFood();
    }

    @GetMapping("/{id}")
    public Food getFoodById(@PathVariable Integer id) {
        return FoodService.getFoodById(id);
    }

    @PutMapping("/{id}")
    public Food updateFood(@PathVariable Integer id,
                           @RequestBody Food food) {
        return FoodService.updateFood(id, food);
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable Integer id) {
        FoodService.deleteFood(id);
        return "Food deleted successfully";
    }
}
