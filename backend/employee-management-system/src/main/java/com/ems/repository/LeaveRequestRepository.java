package com.ems.repository;

import com.ems.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.ems.dto.LeaveAnalyticsDTO;
import org.springframework.data.jpa.repository.Query;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeId(Long employeeId);
    
    long countByStatus(String status);

    long countByEmployeeId(Long employeeId);
    
    @Query("""
    		SELECT new com.ems.dto.LeaveAnalyticsDTO(
    		l.status,
    		COUNT(l)
    		)
    		FROM LeaveRequest l
    		GROUP BY l.status
    		ORDER BY l.status
    		""")
    		List<LeaveAnalyticsDTO> getLeaveAnalytics();

}