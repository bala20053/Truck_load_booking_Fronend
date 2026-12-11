package com.example.TruckLoad_Booking.DTO;

import lombok.Data;

@Data 
public class ChangePassword {

    private String currentPassword;
    private String newPassword;
    private String confirmNewPassword;
}
