package com.ems.controller;

import com.ems.dto.ForgotPasswordRequest;
import com.ems.dto.LoginRequest;
import com.ems.dto.LoginResponse;
import com.ems.dto.RegisterRequest;
import com.ems.dto.ResetPasswordRequest;

import com.ems.entity.Role;
import com.ems.entity.User;

import com.ems.repository.RoleRepository;
import com.ems.repository.UserRepository;

import com.ems.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthService authService;


    // =====================================================
    // REGISTER
    // =====================================================

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request
    ) {


        if (userRepository.existsByUsername(
                request.getUsername()
        )) {

            return ResponseEntity
                    .badRequest()
                    .body("Username already exists");

        }


        Role role =
                roleRepository
                        .findByRoleName(
                                request.getRole()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );


        User user = new User();


        user.setUsername(
                request.getUsername()
        );


        user.setEmail(
                request.getEmail()
        );


        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );


        user.setEnabled(true);


        user.setRole(role);


        userRepository.save(user);


        return ResponseEntity.ok(
                "User Registered Successfully"
        );

    }


    // =====================================================
    // LOGIN
    // =====================================================

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {

        return ResponseEntity.ok(
                authService.login(request)
        );

    }


    // =====================================================
    // FORGOT PASSWORD
    // =====================================================

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody ForgotPasswordRequest request) {

        try {

            String message = authService.forgotPassword(
                    request.getUsername(),
                    request.getEmail()
            );

            return ResponseEntity.ok(message);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // =====================================================
    // RESET PASSWORD
    // =====================================================

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        try {

            String message = authService.resetPassword(
                    request.getUsername(),
                    request.getEmail(),
                    request.getNewPassword(),
                    request.getConfirmPassword()
            );

            return ResponseEntity.ok(message);

        } catch (RuntimeException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
    // =====================================================
    // TEST PASSWORD
    // =====================================================

    @GetMapping("/test")
    public String test() {

        User user =
                userRepository
                        .findByUsername("employee")
                        .get();


        return String.valueOf(
                passwordEncoder.matches(
                        "employee123",
                        user.getPassword()
                )
        );

    }

}