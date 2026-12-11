package com.example.TruckLoad_Booking.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="users")
@Data

public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private  Integer userId;
    
    @Column(unique=true, nullable=false)
    private  String email;

    private String name;

    @JsonIgnore
    private String password;

    private  String role;
}
