package com.example.TruckLoad_Booking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.TruckLoad_Booking.DTO.LoginRequest;
import com.example.TruckLoad_Booking.DTO.LoginResponse;
import com.example.TruckLoad_Booking.Model.Client;
import com.example.TruckLoad_Booking.Model.TruckOwner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.ClientRepository;
import com.example.TruckLoad_Booking.Repository.TruckOwnerRepository;
import com.example.TruckLoad_Booking.Repository.UserRepository;
import com.example.TruckLoad_Booking.Service.LoginService;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private TruckOwnerRepository truckOwnerRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private LoginService loginService;

    @Test
    void loginReturnsClientRoleAndProfileIdentity() {
        User user = user(41, "client@example.com", "CLIENT");
        Client client = new Client();
        client.setClientId(9);
        client.setName("Client Name");

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "encoded")).thenReturn(true);
        when(clientRepository.findByUser_UserId(41)).thenReturn(Optional.of(client));

        Object result = loginService.Login(request(user.getEmail()));

        assertThat(result).isInstanceOf(LoginResponse.class);
        LoginResponse response = (LoginResponse) result;
        assertThat(response.getRole()).isEqualTo("CLIENT");
        assertThat(response.getUserId()).isEqualTo(41);
        assertThat(response.getProfileId()).isEqualTo(9);
        assertThat(response.getName()).isEqualTo("Client Name");
    }

    @Test
    void loginReturnsTruckOwnerRoleAndProfileIdentity() {
        User user = user(42, "owner@example.com", "TRUCK_OWNER");
        TruckOwner owner = new TruckOwner();
        owner.setOwnerId(12);
        owner.setName("Owner Name");

        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "encoded")).thenReturn(true);
        when(truckOwnerRepository.findByUser_UserId(42)).thenReturn(Optional.of(owner));

        Object result = loginService.Login(request(user.getEmail()));

        assertThat(result).isInstanceOf(LoginResponse.class);
        LoginResponse response = (LoginResponse) result;
        assertThat(response.getRole()).isEqualTo("TRUCK_OWNER");
        assertThat(response.getUserId()).isEqualTo(42);
        assertThat(response.getProfileId()).isEqualTo(12);
    }

    @Test
    void loginReturnsFriendlyErrorForIncorrectCredentials() {
        User user = user(43, "client@example.com", "CLIENT");
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "encoded")).thenReturn(false);

        assertThat(loginService.Login(request(user.getEmail())))
                .isEqualTo("Incorrect email or password.");
    }

    private static User user(Integer id, String email, String role) {
        User user = new User();
        user.setUserId(id);
        user.setEmail(email);
        user.setPassword("encoded");
        user.setRole(role);
        return user;
    }

    private static LoginRequest request(String email) {
        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword("password123");
        return request;
    }
}
