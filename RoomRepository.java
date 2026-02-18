package com.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<com.booking.entity.Room, Integer> {

    List<com.booking.entity.Room> findByAvailable(Boolean available);
}
