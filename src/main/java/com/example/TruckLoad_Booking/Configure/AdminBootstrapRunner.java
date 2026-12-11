package com.example.TruckLoad_Booking.Configure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.TruckLoad_Booking.Model.User;
import com.example.TruckLoad_Booking.Repository.UserRepository;

@Component
public class AdminBootstrapRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(AdminBootstrapRunner.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String email;
    private final String password;

    public AdminBootstrapRunner(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${fleet.admin.bootstrap.email:}") String email,
            @Value("${fleet.admin.bootstrap.password:}") String password) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.email = email;
        this.password = password;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (userRepository.existsByRoleIgnoreCase("ADMIN")) {
            logger.info("Admin bootstrap skipped: an ADMIN account already exists.");
            return;
        }

        if ((email == null || email.isBlank()) && (password == null || password.isBlank())) {
            logger.info("Admin bootstrap is not configured; no initial ADMIN account was created.");
            return;
        }

        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            throw new IllegalStateException("Set both FLEET_ADMIN_EMAIL and FLEET_ADMIN_PASSWORD to bootstrap the initial admin.");
        }

        String normalizedEmail = email.trim();
        if (password.length() < 12) {
            throw new IllegalStateException("FLEET_ADMIN_PASSWORD must contain at least 12 characters.");
        }

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalStateException("The configured bootstrap email already belongs to a non-admin account.");
        }

        User admin = new User();
        admin.setEmail(normalizedEmail);
        admin.setPassword(passwordEncoder.encode(password));
        admin.setRole("ADMIN");
        userRepository.save(admin);

        logger.info("Initial ADMIN account created for the configured email address.");
    }
}
