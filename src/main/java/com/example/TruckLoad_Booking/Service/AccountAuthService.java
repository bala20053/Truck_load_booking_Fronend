package com.example.TruckLoad_Booking.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.TruckLoad_Booking.DTO.ForgotPasswordRequest;
import com.example.TruckLoad_Booking.DTO.ResetPasswordRequest;
import com.example.TruckLoad_Booking.DTO.TruckOwnerRegistrationRequest;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class AccountAuthService {

    @Autowired
    private UserRepository userepo;

    @Autowired
    private TruckOwnerRepository truckownerrepo;

    @Autowired
    private PasswordEncoder passEncoder;

    @Transactional
    public String registerTruckOwner(TruckOwnerRegistrationRequest request) {

        if (userepo.existsByEmail(request.getEmail())) {
            return "Email already registered";
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passEncoder.encode(request.getPassword()));
        user.setRole("TRUCK_OWNER");

        User savedUser = userepo.save(user);

        TruckOwner owner = new TruckOwner();
        owner.setName(request.getName());
        owner.setPhone(request.getPhone());
        owner.setCompanyName(request.getCompanyName());
        owner.setAddress(request.getAddress());
        owner.setLicenseNumber(request.getLicenseNumber());
        owner.setVerified(false);
        owner.setUser(savedUser);

        truckownerrepo.save(owner);

        return "Truck Owner Registration Successful";
    }

    public String forgotPassword(ForgotPasswordRequest request) {
        return updatePassword(request.getEmail(), request.getNewPassword(), request.getConfirmNewPassword());
    }

    public String resetPassword(ResetPasswordRequest request) {
        return updatePassword(request.getEmail(), request.getNewPassword(), request.getConfirmNewPassword());
    }

    private String updatePassword(String email, String newPassword, String confirmNewPassword) {
        Optional<User> user = userepo.findByEmail(email);
        if (user.isEmpty()) {
            return "User Not Found";
        }

        if ("ADMIN".equalsIgnoreCase(user.get().getRole())) {
            return "Password reset is disabled for Admin accounts.";
        }

        if (!newPassword.equals(confirmNewPassword)) {
            return "New Password and Confirm Password do not match";
        }

        User u = user.get();
        u.setPassword(passEncoder.encode(newPassword));
        userepo.save(u);

        return "Password Reset Successfully";
    }
}
