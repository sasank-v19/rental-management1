package com.greencloudstack.rentalmanagement.controller;

import com.greencloudstack.rentalmanagement.model.Hostel;
import com.greencloudstack.rentalmanagement.repository.HostelRepository;
import com.greencloudstack.rentalmanagement.service.HostelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hostels")
public class HostelController {

    private final HostelService service;
    private final HostelRepository repository;

    public HostelController(HostelService service, HostelRepository repository){
        this.service = service;
        this.repository = repository;
    }
    @PostMapping
    public Hostel createHostel(@RequestBody Hostel hostel){
        return service.createHostel(hostel);
    }

    @GetMapping
    public List<Hostel> getAllHostels(){
        return service.getAllHostels();
    }

    @PatchMapping("/{id}")
    public Hostel updateHostel(@PathVariable Long id, @RequestBody Hostel updatedHostel){
        Hostel existingHostel = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hostel not found"));
        if (updatedHostel.getName() != null) {
            existingHostel.setName(updatedHostel.getName());
        }

        if (updatedHostel.getAddress() != null) {
            existingHostel.setAddress(updatedHostel.getAddress());
        }
        return repository.save(existingHostel);
    }
}
