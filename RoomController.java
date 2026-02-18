package com.booking.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.room.entity.Room;
import com.room.service.RoomService;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService = new RoomService();

    // Add Room to Hotel
    @PostMapping("/hotel/{hotelId}")
    public Room addRoom(@PathVariable Integer hotelId,
                        @RequestBody Room room) {
        return RoomService.addRoom(hotelId, room);
    }

    // Get All Rooms
    @GetMapping
    public List<Room> getAllRooms() {
        return RoomService.getAllRooms();
    }

    // Get Room By ID
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Integer id) {
        return RoomService.getRoomById(id);
    }

    // Get Available Rooms
    @GetMapping("/available")
    public List<Room> getAvailableRooms() {
        return RoomService.getAvailableRooms();
    }

    // Update Room
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Integer id,
                           @RequestBody Room room) {
        return RoomService.updateRoom(id, room);
    }

    // Delete Room
    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Integer id) {
        RoomService.deleteRoom(id);
        return "Room deleted successfully";
    }

	public RoomService getRoomService() {
		return roomService;
	}
}
