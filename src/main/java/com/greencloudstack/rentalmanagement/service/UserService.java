package com.greencloudstack.rentalmanagement.service;

import com.greencloudstack.rentalmanagement.model.User;
import org.springframework.stereotype.Service;
import com.greencloudstack.rentalmanagement.repository.UserRepository;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createAdmin(){
        User user = new User("Admin", "Admin");
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

}
