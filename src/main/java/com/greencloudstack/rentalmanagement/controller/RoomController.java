package com.greencloudstack.rentalmanagement.controller;

import com.greencloudstack.rentalmanagement.service.RoomService;
import com.greencloudstack.rentalmanagement.model.Room;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService service;
    public RoomController(RoomService service){
        this.service = service;
    }

    @PostMapping("/hostel/{hostelId}")
    public Room addRoom(
            @PathVariable Long hostelId,
            @RequestBody Room room
    ){
        return service.addRoom(hostelId, room);
    }

    @GetMapping
    public List<Room> getAllRooms(){
        return service.getAllRooms();
    }
}
