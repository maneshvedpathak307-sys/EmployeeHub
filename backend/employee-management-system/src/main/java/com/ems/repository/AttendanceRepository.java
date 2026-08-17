package com.ems.repository;

import com.ems.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.ems.dto.AttendanceAnalyticsDTO;
import org.springframework.data.jpa.repository.Query;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Optional<Attendance> findByEmployeeIdAndAttendanceDate(Long employeeId, LocalDate attendanceDate);

    List<Attendance> findByEmployeeId(Long employeeId);
    
    long countByEmployeeId(Long employeeId);
    

    @Query("""
    		SELECT new com.ems.dto.AttendanceAnalyticsDTO(
    		MONTH(a.attendanceDate),
    		COUNT(a)
    		)
    		FROM Attendance a
    		GROUP BY MONTH(a.attendanceDate)
    		ORDER BY MONTH(a.attendanceDate)
    		""")
    		List<AttendanceAnalyticsDTO> getAttendanceAnalytics();
}