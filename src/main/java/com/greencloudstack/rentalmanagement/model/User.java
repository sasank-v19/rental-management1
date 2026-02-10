package com.greencloudstack.rentalmanagement.model;

import jakarta.persistence.*;
@Entity
@Table(name="users")

public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private long id;

    private String name;
    private String role;

    public User(){}

    public User(String name, String role) {
        this.name = name;
        this.role = role;
    }
    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
