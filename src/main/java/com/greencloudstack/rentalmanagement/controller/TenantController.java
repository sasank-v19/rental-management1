package com.greencloudstack.rentalmanagement.controller;
import com.greencloudstack.rentalmanagement.model.Tenant;
import com.greencloudstack.rentalmanagement.service.TenantService;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/tenants")
public class TenantController {

    private final  TenantService service;

    public TenantController(TenantService service){
        this.service = service;
    }

    @PostMapping("/room/{roomId}")
    public Tenant addTenant(
            @PathVariable("roomId") Long roomId,
            @RequestBody Tenant tenant
    ){
        return service.addTenantToRoom(roomId,tenant);
    }

    @GetMapping
    public List<Tenant> getAllTenants(){
        return service.getAllTenants();
    }
}
