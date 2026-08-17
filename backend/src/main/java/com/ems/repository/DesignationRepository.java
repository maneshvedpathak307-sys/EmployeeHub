package com.ems.repository;

import com.ems.entity.Designation;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DesignationRepository extends JpaRepository<Designation, Long> {

    boolean existsByDesignationName(String designationName);
    
    List<Designation> findByDesignationNameContainingIgnoreCase(String keyword);

}