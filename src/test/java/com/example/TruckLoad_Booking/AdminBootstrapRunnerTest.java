package com.example.TruckLoad_Booking;

import static org.assertj.core.api.Assertions.assertThat;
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

import com.example.TruckLoad_Booking.Configure.AdminBootstrapRunner;
import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@ExtendWith(MockitoExtension.class)
class AdminBootstrapRunnerTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Test
    void createsFirstAdminWithEncodedPasswordWhenConfigured() throws Exception {
        AdminBootstrapRunner runner = new AdminBootstrapRunner(
            userRepository, passwordEncoder, "root-admin@example.com", "private-password"
        );
        when(userRepository.existsByRoleIgnoreCase("ADMIN")).thenReturn(false);
        when(userRepository.existsByEmail("root-admin@example.com")).thenReturn(false);
        when(passwordEncoder.encode("private-password")).thenReturn("$2a$encoded");

        runner.run(null);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(userCaptor.capture());
        assertThat(userCaptor.getValue().getEmail()).isEqualTo("root-admin@example.com");
        assertThat(userCaptor.getValue().getRole()).isEqualTo("ADMIN");
        assertThat(userCaptor.getValue().getPassword()).isEqualTo("$2a$encoded");
    }

    @Test
    void skipsBootstrapWhenAnAdminAlreadyExists() throws Exception {
        AdminBootstrapRunner runner = new AdminBootstrapRunner(
            userRepository, passwordEncoder, "root-admin@example.com", "private-password"
        );
        when(userRepository.existsByRoleIgnoreCase("ADMIN")).thenReturn(true);

        runner.run(null);

        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(any(CharSequence.class));
    }
}
