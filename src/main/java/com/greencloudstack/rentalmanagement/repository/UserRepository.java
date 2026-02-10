package com.greencloudstack.rentalmanagement.repository;

import com.greencloudstack.rentalmanagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long>{
}
