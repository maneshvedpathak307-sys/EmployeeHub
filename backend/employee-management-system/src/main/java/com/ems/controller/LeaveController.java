package com.ems.controller;

import com.ems.entity.LeaveRequest;
import com.ems.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping("/employee/leaves/{employeeId}")
    public ResponseEntity<LeaveRequest> applyLeave(
            @PathVariable Long employeeId,
            @RequestBody LeaveRequest leaveRequest) {

        return ResponseEntity.ok(
                leaveService.applyLeave(employeeId, leaveRequest));
    }

    @GetMapping("/employee/leaves/{employeeId}")
    public ResponseEntity<List<LeaveRequest>> getEmployeeLeaves(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                leaveService.getEmployeeLeaves(employeeId));
    }

    @GetMapping("/admin/leaves")
    public ResponseEntity<List<LeaveRequest>> getAllLeaves() {

        return ResponseEntity.ok(
                leaveService.getAllLeaves());
    }

    @PutMapping("/admin/leaves/{leaveId}/approve")
    public ResponseEntity<LeaveRequest> approveLeave(
            @PathVariable Long leaveId) {

        return ResponseEntity.ok(
                leaveService.approveLeave(leaveId));
    }

    @PutMapping("/admin/leaves/{leaveId}/reject")
    public ResponseEntity<LeaveRequest> rejectLeave(
            @PathVariable Long leaveId) {

        return ResponseEntity.ok(
                leaveService.rejectLeave(leaveId));
    }
}