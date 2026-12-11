package com.example.TruckLoad_Booking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.TruckLoad_Booking.DTO.AdminRegistrationRequest;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.UserRepository;
import com.example.TruckLoad_Booking.Service.AdminService;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AdminService adminService;

    @Test
    void registerAdminSavesAdminWithEncodedPassword() {
        AdminRegistrationRequest request = new AdminRegistrationRequest();
        request.setName(" Fleet Admin ");
        request.setEmail(" admin@example.com ");
        request.setPassword("password123");
        request.setConfirmPassword("password123");

        when(userRepository.existsByEmail("admin@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encoded-password");

        adminService.registerAdmin(request);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());
        assertThat(userCaptor.getValue().getName()).isEqualTo("Fleet Admin");
        assertThat(userCaptor.getValue().getEmail()).isEqualTo("admin@example.com");
        assertThat(userCaptor.getValue().getRole()).isEqualTo("ADMIN");
        assertThat(userCaptor.getValue().getPassword()).isEqualTo("encoded-password");
    }

    @Test
    void registerAdminRejectsDuplicateEmail() {
        AdminRegistrationRequest request = new AdminRegistrationRequest();
        request.setName("Fleet Admin");
        request.setEmail("admin@example.com");
        request.setPassword("password123");
        request.setConfirmPassword("password123");
        when(userRepository.existsByEmail("admin@example.com")).thenReturn(true);

        assertThatThrownBy(() -> adminService.registerAdmin(request))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("An account with this email already exists.");
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void registerAdminRejectsPasswordMismatch() {
        AdminRegistrationRequest request = new AdminRegistrationRequest();
        request.setName("Fleet Admin");
        request.setEmail("admin@example.com");
        request.setPassword("password123");
        request.setConfirmPassword("different123");

        assertThatThrownBy(() -> adminService.registerAdmin(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Password and confirm password do not match.");
        verify(userRepository, never()).save(any(User.class));
    }
}
