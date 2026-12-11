package com.example.TruckLoad_Booking.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "truck_owners")
@Data
public class TruckOwner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ownerId;

    private String name;

    private String phone;

    private String companyName;

    private String address;

    private String licenseNumber;

    private boolean verified = false;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}
