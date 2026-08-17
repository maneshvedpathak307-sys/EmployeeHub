package com.ems.service.impl;

import com.ems.entity.Designation;
import com.ems.repository.DesignationRepository;
import com.ems.service.DesignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DesignationServiceImpl implements DesignationService {

    private final DesignationRepository designationRepository;

    @Override
    public Designation addDesignation(Designation designation) {

        if (designationRepository.existsByDesignationName(designation.getDesignationName())) {
            throw new RuntimeException("Designation already exists");
        }

        return designationRepository.save(designation);
    }

    @Override
    public List<Designation> getAllDesignations() {
        return designationRepository.findAll();
    }

    @Override
    public Designation getDesignationById(Long id) {

        return designationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Designation not found"));
    }

    @Override
    public Designation updateDesignation(Long id, Designation designation) {

        Designation existing = designationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Designation not found"));

        existing.setDesignationName(designation.getDesignationName());
        existing.setDescription(designation.getDescription());

        return designationRepository.save(existing);
    }

    @Override
    public void deleteDesignation(Long id) {

        Designation designation = designationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Designation not found"));

        designationRepository.delete(designation);
    }
    
    @Override
    public List<Designation> searchDesignation(String keyword) {
        return designationRepository
                .findByDesignationNameContainingIgnoreCase(keyword);
    }
}