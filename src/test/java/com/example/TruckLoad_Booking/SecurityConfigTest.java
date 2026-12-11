package com.example.TruckLoad_Booking;

import com.example.TruckLoad_Booking.Configure.SecurityConfig;
import com.example.TruckLoad_Booking.Controller.AdminController;
import com.example.TruckLoad_Booking.Controller.CsrfController;
import com.example.TruckLoad_Booking.Controller.LoginController;
import com.example.TruckLoad_Booking.Controller.RegistractionController;
import com.example.TruckLoad_Booking.DTO.AdminRegistrationRequest;
import com.example.TruckLoad_Booking.DTO.LoginRequest;
import com.example.TruckLoad_Booking.DTO.LoginResponse;
import com.example.TruckLoad_Booking.Repository.UserRepository;
import com.example.TruckLoad_Booking.Service.AdminService;
import com.example.TruckLoad_Booking.DTO.RegistrationRequest;
import com.example.TruckLoad_Booking.Service.LoginService;
import com.example.TruckLoad_Booking.Service.RegistractionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({RegistractionController.class, AdminController.class, LoginController.class, CsrfController.class})
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @MockitoBean
    private RegistractionService registractionService;

    @MockitoBean
    private AdminService adminService;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private LoginService loginService;

    @MockitoBean
    private AuthenticationManager authenticationManager;

    @Test
    void registerClient_isPublicAndCallsRegisterClient() throws Exception {
        when(registractionService.registerClient(any(RegistrationRequest.class)))
                .thenReturn("Client Registration Successful");

        String body = """
                {
                  "name": "Ravi Kumar",
                  "email": "ravi@example.com",
                  "password": "password123",
                  "phone": "9876543210",
                  "companyName": "FastHaul Logistics",
                  "address": "Chennai"
                }
                """;

        mockMvc.perform(post("/client/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(content().string("Client Registration Successful"));

        verify(registractionService).registerClient(any(RegistrationRequest.class));
    }

    @Test
    void registerClient_invalidPayload_returnsBadRequestNotForbidden() throws Exception {
        String invalidBody = """
                {
                  "name": "",
                  "email": "not-an-email",
                  "password": "123",
                  "phone": ""
                }
                """;

        mockMvc.perform(post("/client/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void authLogin_isPublic_notBlockedBySecurity() throws Exception {
        when(loginService.Login(any(LoginRequest.class))).thenReturn("Incorrect email or password.");
        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"admin@example.com\",\"password\":\"wrong\"}")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(content().string("Incorrect email or password."));
    }

    @Test
    void csrfEndpointIssuesCookieForFrontend() throws Exception {
        mockMvc.perform(get("/auth/csrf"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.headerName").value("X-CSRF-TOKEN"))
                .andExpect(request().sessionAttribute(
                    "org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository.CSRF_TOKEN",
                    org.hamcrest.Matchers.notNullValue()
                ));
    }

    @Test
    void successfulLoginCreatesAuthenticatedServerSession() throws Exception {
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setEmail("admin@example.com");
        loginResponse.setRole("ADMIN");
        when(loginService.Login(any(LoginRequest.class))).thenReturn(loginResponse);
        when(authenticationManager.authenticate(any())).thenReturn(
            UsernamePasswordAuthenticationToken.authenticated(
                "admin@example.com",
                null,
                java.util.List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ADMIN"))
            )
        );

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"admin@example.com\",\"password\":\"password123\"}")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(request().sessionAttribute(
                    "SPRING_SECURITY_CONTEXT",
                    org.hamcrest.Matchers.instanceOf(org.springframework.security.core.context.SecurityContext.class)
                ));
    }

    @Test
    void adminEndpoint_requiresAdminRole() throws Exception {
        mockMvc.perform(get("/admin/clients"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/admin/clients").with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("client").roles("CLIENT")))
                .andExpect(status().isForbidden());

        when(adminService.getAllClients()).thenReturn(java.util.List.of());
        mockMvc.perform(get("/admin/clients").with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(adminService).getAllClients();
    }

    @Test
    void adminRegistrationIsPublicAndRequiresCsrf() throws Exception {
        String body = """
                {
                  "name": "Fleet Admin",
                  "email": "admin@example.com",
                  "password": "password123",
                  "confirmPassword": "password123"
                }
                """;

        mockMvc.perform(post("/admin/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isForbidden());

        mockMvc.perform(post("/admin/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body)
                        .with(csrf()))
                .andExpect(status().isCreated())
                .andExpect(content().string("Admin account created successfully."));

        verify(adminService).registerAdmin(any(AdminRegistrationRequest.class));
    }

    @Test
    void adminRegistration_rejectsInvalidRequestBody() throws Exception {
        mockMvc.perform(post("/admin/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"not-an-email\",\"password\":\"short\"}")
                        .with(csrf()))
                .andExpect(status().isBadRequest());
    }

    @Test
    void adminRegistration_duplicateEmailReturnsConflict() throws Exception {
        doThrow(new IllegalStateException("An account with this email already exists."))
                .when(adminService).registerAdmin(any(AdminRegistrationRequest.class));

        mockMvc.perform(post("/admin/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Fleet Admin",
                                  "email": "admin@example.com",
                                  "password": "password123",
                                  "confirmPassword": "password123"
                                }
                                """)
                        .with(csrf()))
                .andExpect(status().isConflict())
                .andExpect(content().string("An account with this email already exists."));
    }

    @Test
    void adminRegistration_passwordMismatchReturnsBadRequest() throws Exception {
        doThrow(new IllegalArgumentException("Password and confirm password do not match."))
                .when(adminService).registerAdmin(any(AdminRegistrationRequest.class));

        mockMvc.perform(post("/admin/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Fleet Admin",
                                  "email": "admin@example.com",
                                  "password": "password123",
                                  "confirmPassword": "different123"
                                }
                                """)
                        .with(csrf()))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Password and confirm password do not match."));
    }

    @Test
    void protectedEndpoint_requiresAuthentication() throws Exception {
        mockMvc.perform(get("/client/profile"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void bCryptPasswordEncoderBean_isConfigured() {
        String encoded = passwordEncoder.encode("secret123");
        assertThat(passwordEncoder.matches("secret123", encoded)).isTrue();
    }
}
