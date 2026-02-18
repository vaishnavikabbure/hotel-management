package com.booking.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.hotel.entity.Hotel;
import com.hotel.repository.HotelRepository;
import com.room.entity.Room;
import com.room.repository.RoomRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository RoomRepository;  // remove = null
    private final HotelRepository HotelRepository; // remove = null

    // Add Room to Hotel
    public Room addRoom(Integer hotelId, Room room) {
        Hotel hotel = HotelRepository.findById(hotelId)
                .orElseThrow(() -> new RuntimeException("Hotel not found"));

        room.setHotel(hotel);
        room.setAvailable(true);

        return RoomRepository.save(room);
    }

    // Get All Rooms
    public List<Room> getAllRooms() {
        return "RoomRepository.findAll();
    }

    // Get Room By ID
    public Room getRoomById(Integer id) {
        return RoomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
    }

    // Get Available Rooms
    public List<Room> getAvailableRooms() {
        return RoomRepository.findByAvailable(true);
    }

    // Update Room
    public Room updateRoom(Integer id, Room updatedRoom) {
        Room room = getRoomById(id);

        room.setRoomNumber(updatedRoom.getRoomNumber());
        room.setType(updatedRoom.getType());
        room.setPrice(updatedRoom.getPrice());

        return RoomRepository.save(room);
    }

    // Delete Room
    public void deleteRoom(Integer id) {
        RoomRepository.deleteById(id);
    }
}
