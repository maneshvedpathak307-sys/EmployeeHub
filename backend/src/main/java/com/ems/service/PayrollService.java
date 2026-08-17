package com.ems.service;

import com.ems.entity.Payroll;

import java.util.List;

public interface PayrollService {

    Payroll generatePayroll(Long employeeId, Payroll payroll);

    List<Payroll> getEmployeePayroll(Long employeeId);

    List<Payroll> getAllPayroll();

    Payroll getPayrollById(Long id);

    void deletePayroll(Long id);
    
    Payroll updatePayroll(Long id, Payroll payroll);
}