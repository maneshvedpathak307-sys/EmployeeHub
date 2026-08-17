package com.ems.controller;

import com.ems.dto.EmployeeRequest;
import com.ems.entity.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.FileStorageService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/admin/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final FileStorageService fileStorageService;


    // =====================================================
    // ADD EMPLOYEE
    // =====================================================

    @PostMapping
    public ResponseEntity<Employee> addEmployee(
            @RequestBody EmployeeRequest request) {

        return ResponseEntity.ok(
                employeeService.addEmployee(request)
        );
    }


    // =====================================================
    // GET ALL EMPLOYEES
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        return ResponseEntity.ok(
                employeeService.getAllEmployees()
        );
    }


    // =====================================================
    // GET EMPLOYEE BY ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeService.getEmployeeById(id)
        );
    }


    // =====================================================
    // UPDATE EMPLOYEE
    // =====================================================

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, employee)
        );
    }


    // =====================================================
    // DELETE EMPLOYEE
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                "Employee Deleted Successfully"
        );
    }


    // =====================================================
    // UPLOAD EMPLOYEE PHOTO
    // =====================================================

    @PostMapping("/{id}/upload-photo")
    public ResponseEntity<String> uploadPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file)
            throws IOException {

        Employee employee =
                employeeService.getEmployeeById(id);

        String fileName =
                fileStorageService.uploadFile(file);

        employee.setPhoto(fileName);

        employeeService.updateEmployee(
                id,
                employee
        );

        return ResponseEntity.ok(
                "Photo Uploaded Successfully"
        );
    }


    // =====================================================
    // SEARCH EMPLOYEE
    // =====================================================

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployee(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                employeeService.searchEmployee(keyword)
        );
    }
}