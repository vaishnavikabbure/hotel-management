package com.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.booking.entity.Booking;  // ✅ correct package

public interface BookingRepository extends JpaRepository<Booking, Integer> {
}
