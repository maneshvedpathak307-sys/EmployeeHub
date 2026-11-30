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

        if (request.getUsername() == null ||
                request.getUsername().trim().isEmpty()) {

            throw new RuntimeException(
                    "Username or email is required"
            );
        }

        if (request.getPassword() == null ||
                request.getPassword().isEmpty()) {

            throw new RuntimeException(
                    "Password is required"
            );
        }

        String loginId = request.getUsername().trim();

        // Authenticate using username OR email
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginId,
                        request.getPassword()
                )
        );

        // Retrieve the actual user using username OR email
        User user = userRepository
                .findByUsernameIgnoreCaseOrEmailIgnoreCase(
                        loginId,
                        loginId
                )
                .orElseThrow(
                        () -> new RuntimeException(
                                "User not found"
                        )
                );

        // Generate JWT using actual username
        String token = jwtService.generateToken(
                user.getUsername()
        );

        // Retrieve employee information
        Employee employee = employeeRepository
                .findByUser(user)
                .orElse(null);

        Long employeeId = employee != null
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

        if (user.getEmail() == null ||
                !user.getEmail().equalsIgnoreCase(email)) {

            throw new RuntimeException(
                    "Username and email do not match"
            );
        }

        // Employee forgot-password flow cannot reset ADMIN.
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

        if (user.getEmail() == null ||
                !user.getEmail().equalsIgnoreCase(email)) {

            throw new RuntimeException(
                    "Username and email do not match"
            );
        }

        // Prevent resetting ADMIN password through employee flow.
        if (!user.getRole()
                .getRoleName()
                .equals("EMPLOYEE")) {

            throw new RuntimeException(
                    "Admin password reset is not available here"
            );
        }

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

        if (!newPassword.equals(confirmPassword)) {

            throw new RuntimeException(
                    "Passwords do not match"
            );
        }

        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);

        return "Password reset successfully";
    }
}