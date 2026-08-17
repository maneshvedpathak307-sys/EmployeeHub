package com.ems.service;

import com.ems.entity.Payroll;

public interface PdfService {

    byte[] generateSalarySlip(Payroll payroll);

}