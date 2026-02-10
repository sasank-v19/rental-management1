package com.greencloudstack.rentalmanagement.model;
import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.Data;


@Entity
@Table(name="hostels")
@Data
public class Hostel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String Address;

    public Hostel(){}



}
