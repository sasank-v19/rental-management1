package com.greencloudstack.rentalmanagement.service;
import com.greencloudstack.rentalmanagement.model.Hostel;
import com.greencloudstack.rentalmanagement.repository.HostelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HostelService {

    private HostelRepository repository;

    public HostelService(HostelRepository repository) {

        this.repository = repository;
    }
    public Hostel createHostel(Hostel hostel){
        return repository.save(hostel);
    }
    public List<Hostel> getAllHostels(){

        return repository.findAll();
    }

}
