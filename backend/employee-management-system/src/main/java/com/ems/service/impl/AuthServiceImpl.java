package com.ems.service.impl;

import com.ems.dto.LoginRequest;
import com.ems.dto.LoginResponse;
import com.ems.entity.Employee;
import com.ems.entity.User;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.UserRepository;
import com.ems.security.JwtService;
import com.ems.service.AuthService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;

    private final UserRepository userRepository;

    private final JwtService jwtService;

    private final EmployeeRepository employeeRepository;

    private final PasswordEncoder passwordEncoder;


    // =====================================================
    // LOGIN
    // =====================================================

    @Override
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );

        String token =
                jwtService.generateToken(
                        user.getUsername()
                );

        Employee employee =
                employeeRepository
                        .findByUser(user)
                        .orElse(null);

        Long employeeId =
                employee != null
                        ? employee.getId()
                        : null;

        return new LoginResponse(
                token,
                user.getRole().getRoleName(),
                employeeId,
                user.getUsername()
        );
    }


    // =====================================================
    // FORGOT PASSWORD
    // =====================================================

    @Override
    public String forgotPassword(
            String username,
            String email
    ) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Username not found"
                        )
                );


        // Check email
        if (!user.getEmail().equalsIgnoreCase(email)) {

            throw new RuntimeException(
                    "Username and email do not match"
            );
        }


        // IMPORTANT:
        // Employee forgot-password flow
        // cannot reset ADMIN account.

        if (!user.getRole()
                .getRoleName()
                .equals("EMPLOYEE")) {

            throw new RuntimeException(
                    "Admin password reset is not available here"
            );
        }


        return "Account verified. You can reset your password.";
    }


    // =====================================================
    // RESET PASSWORD
    // =====================================================

    @Override
    public String resetPassword(
            String username,
            String email,
            String newPassword,
            String confirmPassword
    ) {

        User user = userRepository
                .findByUsername(username)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Username not found"
                        )
                );


        // Check email

        if (!user.getEmail().equalsIgnoreCase(email)) {

            throw new RuntimeException(
                    "Username and email do not match"
            );
        }


        // IMPORTANT:
        // Prevent resetting ADMIN password
        // through employee forgot-password.

        if (!user.getRole()
                .getRoleName()
                .equals("EMPLOYEE")) {

            throw new RuntimeException(
                    "Admin password reset is not available here"
            );
        }


        // Check new password

        if (newPassword == null ||
                newPassword.trim().isEmpty()) {

            throw new RuntimeException(
                    "New password is required"
            );
        }


        if (newPassword.length() < 6) {

            throw new RuntimeException(
                    "Password must contain at least 6 characters"
            );
        }


        // Confirm password

        if (!newPassword.equals(confirmPassword)) {

            throw new RuntimeException(
                    "Passwords do not match"
            );
        }


        // Encode password

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );


        userRepository.save(user);


        return "Password reset successfully";
    }
}