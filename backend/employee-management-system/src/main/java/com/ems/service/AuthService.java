package com.ems.service;

import com.ems.dto.LoginRequest;
import com.ems.dto.LoginResponse;

public interface AuthService {

    // LOGIN
    LoginResponse login(LoginRequest request);

    // FORGOT PASSWORD
    String forgotPassword(
            String username,
            String email
    );

    // RESET PASSWORD
    String resetPassword(
            String username,
            String email,
            String newPassword,
            String confirmPassword
    );
}