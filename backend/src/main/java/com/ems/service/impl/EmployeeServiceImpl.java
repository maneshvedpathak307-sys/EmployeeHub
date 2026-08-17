package com.ems.service.impl;

import com.ems.dto.EmployeeRequest;
import com.ems.entity.Department;
import com.ems.entity.Designation;
import com.ems.entity.Employee;
import com.ems.entity.Role;
import com.ems.entity.User;

import com.ems.repository.DepartmentRepository;
import com.ems.repository.DesignationRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.RoleRepository;
import com.ems.repository.UserRepository;

import com.ems.service.EmployeeService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl
        implements EmployeeService {


    private final EmployeeRepository employeeRepository;

    private final DepartmentRepository departmentRepository;

    private final DesignationRepository designationRepository;

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;


    // =====================================================
    // ADD EMPLOYEE
    // =====================================================

    @Override
    public Employee addEmployee(
            EmployeeRequest request) {


        Department department =
                departmentRepository
                        .findById(request.getDepartmentId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Department not found"
                                )
                        );


        Designation designation =
                designationRepository
                        .findById(request.getDesignationId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Designation not found"
                                )
                        );


        Role role =
                roleRepository
                        .findByRoleName("EMPLOYEE")
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Role not found"
                                )
                        );


        // =================================================
        // CREATE USER ACCOUNT
        // =================================================

        User user = new User();

        user.setUsername(
                request.getUsername()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setEmail(
                request.getEmail()
        );

        user.setEnabled(true);

        user.setRole(role);


        userRepository.save(user);


        // =================================================
        // CREATE EMPLOYEE
        // =================================================

        Employee employee = new Employee();

        employee.setEmployeeCode(
                request.getEmployeeCode()
        );

        employee.setFirstName(
                request.getFirstName()
        );

        employee.setLastName(
                request.getLastName()
        );

        employee.setEmail(
                request.getEmail()
        );

        employee.setPhone(
                request.getPhone()
        );

        employee.setGender(
                request.getGender()
        );

        employee.setDob(
                request.getDob()
        );

        employee.setAddress(
                request.getAddress()
        );

        employee.setJoiningDate(
                request.getJoiningDate()
        );

        employee.setStatus(
                request.getStatus()
        );

        employee.setDepartment(
                department
        );

        employee.setDesignation(
                designation
        );

        employee.setUser(
                user
        );


        return employeeRepository.save(employee);
    }


    // =====================================================
    // GET ALL EMPLOYEES
    // =====================================================

    @Override
    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();

    }


    // =====================================================
    // GET EMPLOYEE BY ID
    // =====================================================

    @Override
    public Employee getEmployeeById(
            Long id) {

        return employeeRepository
                .findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Employee not found"
                        )
                );

    }


    // =====================================================
    // UPDATE EMPLOYEE
    // =====================================================

    @Override
    public Employee updateEmployee(
            Long id,
            Employee employee) {


        Employee existing =
                getEmployeeById(id);


        existing.setEmployeeCode(
                employee.getEmployeeCode()
        );

        existing.setFirstName(
                employee.getFirstName()
        );

        existing.setLastName(
                employee.getLastName()
        );

        existing.setEmail(
                employee.getEmail()
        );

        existing.setPhone(
                employee.getPhone()
        );

        existing.setGender(
                employee.getGender()
        );

        existing.setDob(
                employee.getDob()
        );

        existing.setAddress(
                employee.getAddress()
        );

        existing.setJoiningDate(
                employee.getJoiningDate()
        );

        existing.setDepartment(
                employee.getDepartment()
        );

        existing.setDesignation(
                employee.getDesignation()
        );

        existing.setPhoto(
                employee.getPhoto()
        );

        existing.setStatus(
                employee.getStatus()
        );


        return employeeRepository.save(
                existing
        );

    }


    // =====================================================
    // DELETE EMPLOYEE
    // =====================================================

    @Override
    public void deleteEmployee(
            Long id) {

        employeeRepository.deleteById(id);

    }


    // =====================================================
    // SEARCH EMPLOYEE
    // =====================================================

    @Override
    public List<Employee> searchEmployee(
            String keyword) {

        return employeeRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmployeeCodeContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword,
                        keyword,
                        keyword,
                        keyword
                );

    }


    // =====================================================
    // UPDATE EMPLOYEE PROFILE
    // =====================================================

    @Override
    public Employee updateEmployeeProfile(
            Long id,
            Employee employee) {


        Employee existing =
                getEmployeeById(id);


        existing.setPhone(
                employee.getPhone()
        );

        existing.setAddress(
                employee.getAddress()
        );

        existing.setPhoto(
                employee.getPhoto()
        );


        return employeeRepository.save(
                existing
        );

    }


    // =====================================================
    // GET EMPLOYEE BY USER ID
    // =====================================================

    @Override
    public Employee getEmployeeByUserId(
            Long userId) {

        return employeeRepository
                .findByUserId(userId)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Employee not found"
                        )
                );

    }

}