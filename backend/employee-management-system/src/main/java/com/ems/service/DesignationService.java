package com.ems.service;

import com.ems.entity.Designation;
import java.util.List;

public interface DesignationService {

    Designation addDesignation(Designation designation);

    List<Designation> getAllDesignations();

    Designation getDesignationById(Long id);

    Designation updateDesignation(Long id, Designation designation);

    void deleteDesignation(Long id);
    
    List<Designation> searchDesignation(String keyword);

}