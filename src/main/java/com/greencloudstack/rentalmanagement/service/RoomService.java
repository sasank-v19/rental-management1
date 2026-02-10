package com.greencloudstack.rentalmanagement.service;

import org.apache.catalina.Host;
import org.springframework.stereotype.Service;
import com.greencloudstack.rentalmanagement.model.Room;
import com.greencloudstack.rentalmanagement.repository.RoomRepository;
import com.greencloudstack.rentalmanagement.repository.HostelRepository;
import com.greencloudstack.rentalmanagement.model.Hostel;

import java.util.List;

@Service
public class RoomService {
    private final HostelRepository hostelRepository;
    private final RoomRepository roomRepository;

    public RoomService(HostelRepository hostelRepository, RoomRepository roomRepository) {
        this.hostelRepository = hostelRepository;
        this.roomRepository = roomRepository;
    }

    public Room addRoom(Long hostelId, Room room){
        Hostel hostel = hostelRepository.findById(hostelId).orElseThrow(()-> new RuntimeException("Hostel not found"));
        room.setHostel(hostel);
        room.setOccupiedBeds(0);
        return roomRepository.save(room);
    }
    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }

}
