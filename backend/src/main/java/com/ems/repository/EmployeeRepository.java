package com.ems.repository;

import com.ems.dto.DepartmentAnalyticsDTO;
import com.ems.entity.Employee;
import com.ems.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.List;


public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmployeeCode(String employeeCode);

    List<Employee> findByFirstNameContainingIgnoreCase(String firstName);

    boolean existsByEmail(String email);
    
    long countByStatus(String status);
    
    Optional<Employee>findByUser(User user);
    
    Optional<Employee>findByUserId(Long userId);
   

    List<Employee> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmployeeCodeContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String firstName,
            String lastName,
            String employeeCode,
            String email
    );
    
    @Query("""
    		SELECT new com.ems.dto.DepartmentAnalyticsDTO(
    		d.departmentName,
    		COUNT(e)
    		)
    		FROM Employee e
    		JOIN e.department d
    		GROUP BY d.departmentName
    		ORDER BY d.departmentName
    		""")
    		List<DepartmentAnalyticsDTO> getDepartmentAnalytics();
}