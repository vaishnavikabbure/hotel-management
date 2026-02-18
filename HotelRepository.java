package com.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<com.booking.entity.Hotel, Integer> {
}
