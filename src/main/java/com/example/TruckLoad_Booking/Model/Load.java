package com.example.TruckLoad_Booking.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "loads")
@Data
public class Load {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer loadId;

    private String pickupLocation;

    private String dropLocation;

    private String materialType;

    private Double weight;

    private String requiredTruckType;

    private String pickupDate;

    private String status = "OPEN";

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;
}
