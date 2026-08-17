package com.ems.controller;

import com.ems.entity.Payroll;
import com.ems.service.PayrollService;
import com.ems.service.PdfService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping("/admin/payroll/{employeeId}")
    public ResponseEntity<Payroll> generatePayroll(
            @PathVariable Long employeeId,
            @RequestBody Payroll payroll) {

        return ResponseEntity.ok(
                payrollService.generatePayroll(employeeId, payroll));
    }
    
    private final PdfService pdfService;
    
    @GetMapping("/admin/payroll/{id}/pdf")
    public ResponseEntity<byte[]> downloadSalarySlip(
            @PathVariable Long id) {

        Payroll payroll = payrollService.getPayrollById(id);

        byte[] pdf = pdfService.generateSalarySlip(payroll);

        return ResponseEntity.ok()
                .header("Content-Disposition",
                        "attachment; filename=SalarySlip.pdf")
                .header("Content-Type", "application/pdf")
                .body(pdf);
    }

    @GetMapping("/employee/payroll/{employeeId}")
    public ResponseEntity<List<Payroll>> getEmployeePayroll(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                payrollService.getEmployeePayroll(employeeId));
    }

    @GetMapping("/admin/payroll")
    public ResponseEntity<List<Payroll>> getAllPayroll() {

        return ResponseEntity.ok(
                payrollService.getAllPayroll());
    }

    @GetMapping("/admin/payroll/{id}")
    public ResponseEntity<Payroll> getPayrollById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                payrollService.getPayrollById(id));
    }

    @DeleteMapping("/admin/payroll/{id}")
    public ResponseEntity<String> deletePayroll(
            @PathVariable Long id) {

        payrollService.deletePayroll(id);

        return ResponseEntity.ok("Payroll Deleted Successfully");
    }
    
    @PutMapping("/admin/payroll/{id}")
    public ResponseEntity<Payroll> updatePayroll(
            @PathVariable Long id,
            @RequestBody Payroll payroll) {

        return ResponseEntity.ok(
                payrollService.updatePayroll(id, payroll));
    }
    
    @GetMapping("/employee/payroll/{id}/pdf")
    public ResponseEntity<byte[]> downloadEmployeeSalarySlip(
            @PathVariable Long id) {

        Payroll payroll = payrollService.getPayrollById(id);

        byte[] pdf = pdfService.generateSalarySlip(payroll);

        return ResponseEntity.ok()
                .header("Content-Disposition",
                        "attachment; filename=SalarySlip.pdf")
                .header("Content-Type", "application/pdf")
                .body(pdf);
    }
}