package com.greencloudstack.rentalmanagement.repository;

import com.greencloudstack.rentalmanagement.model.Hostel;
import org.springframework.data.jpa.repository.JpaRepository;
public interface HostelRepository extends JpaRepository<Hostel, Long> {
}
