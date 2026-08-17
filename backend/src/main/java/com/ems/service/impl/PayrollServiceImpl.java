package com.ems.service.impl;

import com.ems.entity.Employee;
import com.ems.entity.Payroll;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.PayrollRepository;
import com.ems.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public Payroll updatePayroll(Long id, Payroll payroll) {

        Payroll existing = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        existing.setBasicSalary(payroll.getBasicSalary());
        existing.setAllowances(payroll.getAllowances());
        existing.setDeductions(payroll.getDeductions());

        existing.setNetSalary(
                payroll.getBasicSalary()
                + payroll.getAllowances()
                - payroll.getDeductions());

        existing.setMonth(payroll.getMonth());
        existing.setYear(payroll.getYear());

        return payrollRepository.save(existing);
    }

    @Override
    public List<Payroll> getEmployeePayroll(Long employeeId) {
        return payrollRepository.findByEmployeeId(employeeId);
    }

    @Override
    public List<Payroll> getAllPayroll() {
        return payrollRepository.findAll();
    }

    @Override
    public Payroll getPayrollById(Long id) {

        return payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));
    }

    @Override
    public void deletePayroll(Long id) {

        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        payrollRepository.delete(payroll);
    }
    
    @Override
    public Payroll generatePayroll(Long employeeId, Payroll payroll) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        payroll.setEmployee(employee);

        payroll.setNetSalary(
                payroll.getBasicSalary()
                + payroll.getAllowances()
                - payroll.getDeductions());

        return payrollRepository.save(payroll);
    }
}