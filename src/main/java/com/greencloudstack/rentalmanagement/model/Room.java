package com.greencloudstack.rentalmanagement.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="rooms")
@Data
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private int capacity;
    private int occupiedBeds;

    @ManyToOne
    @JoinColumn(name="hostel_id")
    private Hostel hostel;

    public Room() {}
}
