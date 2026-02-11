package com.greencloudstack.rentalmanagement.service;

import com.greencloudstack.rentalmanagement.model.Room;
import com.greencloudstack.rentalmanagement.repository.RoomRepository;
import com.greencloudstack.rentalmanagement.model.Tenant;
import com.greencloudstack.rentalmanagement.repository.TenantRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TenantService {

    private TenantRepository tenantRepository;
    private RoomRepository roomRepository;

    public TenantService(TenantRepository tenantRepository, RoomRepository roomRepository) {
        this.tenantRepository = tenantRepository;
        this.roomRepository = roomRepository;
    }

    public Tenant addTenantToRoom(Long roomId, Tenant tenant) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found!"));

        // occupancy check
        if (room.getOccupiedBeds() >= room.getCapacity()) {
            throw new RuntimeException("Room already full");
        }

        // assign tenant to room
        tenant.setRoom(room);

        // ✅ increase occupancy
        room.setOccupiedBeds(room.getOccupiedBeds() + 1);

        // ✅ save updated room
        roomRepository.save(room);

        // save tenant
        return tenantRepository.save(tenant);
    }


    //getting all the tenants information with rooms and also hostel
    public List<Tenant> getAllTenants(){
        return tenantRepository.findAll();
    }
}
