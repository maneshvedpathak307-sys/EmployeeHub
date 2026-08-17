package com.ems.service;

import com.ems.dto.ReportSummaryDTO;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {

    ReportSummaryDTO getSummaryReport();
    void generateSummaryPdf(HttpServletResponse response);

}