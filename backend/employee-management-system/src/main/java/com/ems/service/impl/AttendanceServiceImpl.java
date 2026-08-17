package com.ems.service.impl;

import com.ems.entity.Attendance;
import com.ems.entity.Employee;
import com.ems.repository.AttendanceRepository;
import com.ems.repository.EmployeeRepository;
import com.ems.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final EmployeeRepository employeeRepository;


    // =====================================================
    // EMPLOYEE CHECK-IN
    // =====================================================

    @Override
    public Attendance checkIn(Long employeeId) {

        Employee employee =
                employeeRepository.findById(employeeId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"
                                )
                        );


        LocalDate today =
                LocalDate.now();


        // Check whether attendance already exists

        attendanceRepository
                .findByEmployeeIdAndAttendanceDate(
                        employeeId,
                        today
                )
                .ifPresent(a -> {

                    throw new RuntimeException(
                            "Attendance already marked today"
                    );

                });


        Attendance attendance =
                new Attendance();


        attendance.setEmployee(
                employee
        );

        attendance.setAttendanceDate(
                today
        );

        attendance.setCheckIn(
                LocalTime.now()
        );

        attendance.setStatus(
                "Present"
        );


        return attendanceRepository.save(
                attendance
        );
    }


    // =====================================================
    // EMPLOYEE CHECK-OUT
    // =====================================================

    @Override
    public Attendance checkOut(Long employeeId) {

        LocalDate today =
                LocalDate.now();


        Attendance attendance =
                attendanceRepository
                        .findByEmployeeIdAndAttendanceDate(
                                employeeId,
                                today
                        )
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Check-In not found"
                                )
                        );


        attendance.setCheckOut(
                LocalTime.now()
        );


        return attendanceRepository.save(
                attendance
        );
    }


    // =====================================================
    // TODAY'S ATTENDANCE
    // =====================================================

    @Override
    public Attendance getTodayAttendance(
            Long employeeId
    ) {

        LocalDate today =
                LocalDate.now();


        return attendanceRepository
                .findByEmployeeIdAndAttendanceDate(
                        employeeId,
                        today
                )
                .orElse(null);
    }


    // =====================================================
    // EMPLOYEE ATTENDANCE HISTORY
    // =====================================================

    @Override
    public List<Attendance> getAttendanceHistory(
            Long employeeId
    ) {

        return attendanceRepository
                .findByEmployeeId(employeeId);
    }


    // =====================================================
    // ADMIN - ALL ATTENDANCE
    // =====================================================

    @Override
    public List<Attendance> getAllAttendance() {

        return attendanceRepository.findAll();
    }

}