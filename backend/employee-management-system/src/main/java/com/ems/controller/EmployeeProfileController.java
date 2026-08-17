package com.ems.controller;

import com.ems.entity.Employee;
import com.ems.entity.User;
import com.ems.repository.UserRepository;
import com.ems.service.EmployeeService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeProfileController {

    private final UserRepository userRepository;
    private final EmployeeService employeeService;


    // =====================================================
    // GET LOGGED-IN EMPLOYEE PROFILE
    // =====================================================

    @GetMapping("/profile")
    public ResponseEntity<Employee> getProfile(
            Authentication authentication) {


        // =================================================
        // GET USERNAME FROM JWT
        // =================================================

        String username =
                authentication.getName();


        // =================================================
        // FIND USER
        // =================================================

        User user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User Not Found"
                                )
                        );


        // =================================================
        // FIND EMPLOYEE
        // =================================================

        Employee employee =
                employeeService.getEmployeeByUserId(
                        user.getId()
                );


        return ResponseEntity.ok(employee);
    }


    // =====================================================
    // UPDATE LOGGED-IN EMPLOYEE PROFILE
    // =====================================================

    @PutMapping("/profile")
    public ResponseEntity<Employee> updateProfile(
            Authentication authentication,
            @RequestBody Employee employee) {


        // =================================================
        // GET USERNAME FROM JWT
        // =================================================

        String username =
                authentication.getName();


        // =================================================
        // FIND USER
        // =================================================

        User user =
                userRepository
                        .findByUsername(username)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User Not Found"
                                )
                        );


        // =================================================
        // FIND EMPLOYEE
        // =================================================

        Employee existingEmployee =
                employeeService.getEmployeeByUserId(
                        user.getId()
                );


        // =================================================
        // UPDATE ONLY PROFILE FIELDS
        // =================================================

        existingEmployee.setPhone(
                employee.getPhone()
        );

        existingEmployee.setAddress(
                employee.getAddress()
        );

        existingEmployee.setPhoto(
                employee.getPhoto()
        );


        // =================================================
        // SAVE
        // =================================================

        Employee updatedEmployee =
                employeeService.updateEmployeeProfile(
                        existingEmployee.getId(),
                        existingEmployee
                );


        return ResponseEntity.ok(
                updatedEmployee
        );
    }
}