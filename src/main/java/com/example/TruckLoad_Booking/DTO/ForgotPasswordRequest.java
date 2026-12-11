package com.example.TruckLoad_Booking.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ForgotPasswordRequest {

    @NotBlank(message = "Email is Required")
    @Email(message = "Enter Valid Email")
    private String email;

    @NotBlank(message = "New Password is Required")
    @Size(min = 8, message = "Minimum 8 Characters Required")
    private String newPassword;

    @NotBlank(message = "Confirm Password is Required")
    private String confirmNewPassword;
}
