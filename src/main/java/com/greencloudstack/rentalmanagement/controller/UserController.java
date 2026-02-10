package com.greencloudstack.rentalmanagement.controller;
import com.greencloudstack.rentalmanagement.model.User;
import com.greencloudstack.rentalmanagement.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/admin")
    public User createAdmin() {
        return userService.createAdmin();
    }

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

}

