package com.example.TruckLoad_Booking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.TruckLoad_Booking.DTO.ResetPasswordRequest;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;
import com.example.TruckLoad_Booking.Service.AccountAuthService;

@ExtendWith(MockitoExtension.class)
class AccountAuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private TruckOwnerRepository truckOwnerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AccountAuthService accountAuthService;

    @Test
    void publicPasswordResetCannotChangeAdminPassword() {
        User admin = new User();
        admin.setEmail("admin@example.com");
        admin.setRole("ADMIN");
        when(userRepository.findByEmail(admin.getEmail())).thenReturn(Optional.of(admin));

        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setEmail(admin.getEmail());
        request.setNewPassword("new-password-value");
        request.setConfirmNewPassword("new-password-value");

        assertThat(accountAuthService.resetPassword(request))
                .isEqualTo("Password reset is disabled for Admin accounts.");
        verify(passwordEncoder, never()).encode(any(CharSequence.class));
        verify(userRepository, never()).save(any(User.class));
    }
}
