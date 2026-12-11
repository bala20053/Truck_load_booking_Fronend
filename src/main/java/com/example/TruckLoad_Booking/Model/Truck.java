package com.example.TruckLoad_Booking.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "trucks")
@Data
public class Truck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer truckId;

    @Column(unique = true, nullable = false)
    private String truckNumber;

    private String truckType;

    private Double capacity;

    private String currentLocation;

    private boolean available = true;

    private boolean verified = false;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private TruckOwner truckOwner;
}
