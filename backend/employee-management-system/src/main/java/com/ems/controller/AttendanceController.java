package com.ems.controller;

import com.ems.entity.Attendance;
import com.ems.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AttendanceController {

    private final AttendanceService attendanceService;


    // =====================================================
    // EMPLOYEE CHECK-IN
    // =====================================================

    @PostMapping("/employee/attendance/checkin/{employeeId}")
    public ResponseEntity<Attendance> checkIn(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                attendanceService.checkIn(employeeId)
        );
    }


    // =====================================================
    // EMPLOYEE CHECK-OUT
    // =====================================================

    @PostMapping("/employee/attendance/checkout/{employeeId}")
    public ResponseEntity<Attendance> checkOut(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                attendanceService.checkOut(employeeId)
        );
    }


    // =====================================================
    // TODAY'S ATTENDANCE
    // =====================================================

    @GetMapping("/employee/attendance/today/{employeeId}")
    public ResponseEntity<Attendance> todayAttendance(
            @PathVariable Long employeeId) {

        Attendance attendance =
                attendanceService.getTodayAttendance(
                        employeeId
                );


        if (attendance == null) {

            return ResponseEntity.notFound().build();

        }


        return ResponseEntity.ok(
                attendance
        );
    }


    // =====================================================
    // EMPLOYEE ATTENDANCE HISTORY
    // =====================================================

    @GetMapping("/employee/attendance/history/{employeeId}")
    public ResponseEntity<List<Attendance>> attendanceHistory(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceHistory(
                        employeeId
                )
        );
    }


    // =====================================================
    // ADMIN - ALL ATTENDANCE
    // =====================================================

    @GetMapping("/admin/attendance")
    public ResponseEntity<List<Attendance>> getAllAttendance() {

        return ResponseEntity.ok(
                attendanceService.getAllAttendance()
        );
    }

}