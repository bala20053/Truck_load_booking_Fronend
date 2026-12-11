package com.example.TruckLoad_Booking.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TruckLoad_Booking.DTO.LoginRequest;
import com.example.TruckLoad_Booking.DTO.LoginResponse;
import com.example.TruckLoad_Booking.Service.LoginService;

@RestController 
@RequestMapping ("/auth")
public class LoginController {

    @Autowired 
    private LoginService logser;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private SecurityContextRepository securityContextRepository;

    @Autowired
    private SessionAuthenticationStrategy sessionAuthenticationStrategy;

    @PostMapping("/login")
    public Object login(
            @RequestBody LoginRequest log,
            HttpServletRequest request,
            HttpServletResponse response) {

        Object result = logser.Login(log);
            if (!(result instanceof LoginResponse)) {
            return result;
        }

        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(log.getEmail(), log.getPassword())
        );
        sessionAuthenticationStrategy.onAuthentication(authentication, request, response);

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);

        return result;
    }
}
