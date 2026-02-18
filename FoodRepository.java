package com.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<com.booking.entity.Food, Integer> {
}
