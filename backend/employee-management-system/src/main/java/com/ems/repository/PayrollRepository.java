package com.ems.repository;

import com.ems.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

import com.ems.dto.PayrollAnalyticsDTO;
import org.springframework.data.jpa.repository.Query;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmployeeId(Long employeeId);
    Optional<Payroll> findTopByEmployeeIdOrderByIdDesc(Long employeeId);
    
    @Query("""
    		SELECT new com.ems.dto.PayrollAnalyticsDTO(
    		p.month,
    		SUM(p.netSalary)
    		)
    		FROM Payroll p
    		GROUP BY p.month
    		ORDER BY p.month
    		""")
    		List<PayrollAnalyticsDTO> getPayrollAnalytics();

}