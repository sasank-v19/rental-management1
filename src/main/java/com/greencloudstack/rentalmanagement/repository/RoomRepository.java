package com.greencloudstack.rentalmanagement.repository;
import com.greencloudstack.rentalmanagement.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByOccupiedBedsLessThan(int capacity);
}
