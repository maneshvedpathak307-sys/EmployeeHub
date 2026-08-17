package com.ems.controller;

import com.ems.entity.Designation;
import com.ems.service.DesignationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/designations")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class DesignationController {

    private final DesignationService designationService;

    @PostMapping
    public ResponseEntity<Designation> addDesignation(
            @RequestBody Designation designation) {

        return ResponseEntity.ok(
                designationService.addDesignation(designation));
    }

    @GetMapping
    public ResponseEntity<List<Designation>> getAllDesignations() {

        return ResponseEntity.ok(
                designationService.getAllDesignations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Designation> getDesignationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                designationService.getDesignationById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Designation> updateDesignation(
            @PathVariable Long id,
            @RequestBody Designation designation) {

        return ResponseEntity.ok(
                designationService.updateDesignation(id, designation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDesignation(
            @PathVariable Long id) {

        designationService.deleteDesignation(id);

        return ResponseEntity.ok("Designation Deleted Successfully");
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Designation>> searchDesignation(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                designationService.searchDesignation(keyword));
    }
}