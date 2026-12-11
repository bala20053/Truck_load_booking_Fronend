package com.example.TruckLoad_Booking.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@Service
public class TruckOwnerService {

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    @Autowired
    private UserRepository userepo;

    public Optional<TruckOwner> getTruckOwnerById(Integer id) {

        return truckownerrepo.findById(id);
    }

    public Optional<TruckOwner> getProfile(Integer userId) {

        return truckownerrepo.findByUser_UserId(userId);
    }

    public String updateTruckOwner(Integer id, TruckOwner updatedOwner) {

        Optional<TruckOwner> owner = truckownerrepo.findById(id);

        if (owner.isPresent()) {

            TruckOwner o = owner.get();

            if (updatedOwner.getName() != null) {
                o.setName(updatedOwner.getName());
            }
            if (updatedOwner.getPhone() != null) {
                o.setPhone(updatedOwner.getPhone());
            }
            if (updatedOwner.getCompanyName() != null) {
                o.setCompanyName(updatedOwner.getCompanyName());
            }
            if (updatedOwner.getAddress() != null) {
                o.setAddress(updatedOwner.getAddress());
            }
            if (updatedOwner.getLicenseNumber() != null) {
                o.setLicenseNumber(updatedOwner.getLicenseNumber());
            }

            truckownerrepo.save(o);

            return "Truck Owner Details Updated Successfully";
        }
        else {

            return "Truck Owner Not Found";
        }
    }

    public String deleteTruckOwner(Integer id) {

        Optional<TruckOwner> owner = truckownerrepo.findById(id);

        if (owner.isPresent()) {

            TruckOwner o = owner.get();
            User u = o.getUser();

            truckownerrepo.delete(o);

            if (u != null) {
                userepo.delete(u);
            }

            return "Truck Owner Deleted Successfully";
        }
        else {

            return "Truck Owner Not Found";
        }
    }
}
