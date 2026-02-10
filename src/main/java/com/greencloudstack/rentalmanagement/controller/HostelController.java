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

    public HostelController(HostelService service){
        this.service = service;
    }
    @PostMapping
    public Hostel createHostel(@RequestBody Hostel hostel){
        return service.createHostel(hostel);
    }

    @GetMapping
    public List<Hostel> getAllHostels(){
        return service.getAllHostels();
    }
}
