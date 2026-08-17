package com.ems.service.impl;

import com.ems.entity.Payroll;
import com.ems.service.PdfService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;

@Service
public class PdfServiceImpl implements PdfService {

    @Override
    public byte[] generateSalarySlip(Payroll payroll) {

        try {

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            Document document = new Document(PageSize.A4, 40, 40, 40, 40);

            PdfWriter.getInstance(document, outputStream);

            document.open();

            // -----------------------
            // Fonts
            // -----------------------

            Font titleFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 22, BaseColor.WHITE);

            Font headingFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);

            Font normalFont = FontFactory.getFont(
                    FontFactory.HELVETICA, 11, BaseColor.BLACK);

            Font tableHeader = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);

            Font tableData = FontFactory.getFont(
                    FontFactory.HELVETICA, 11, BaseColor.BLACK);

            Font greenFont = FontFactory.getFont(
                    FontFactory.HELVETICA_BOLD, 14, new BaseColor(0,153,0));

            // -----------------------
            // Blue Header
            // -----------------------

            PdfPTable header = new PdfPTable(1);
            header.setWidthPercentage(100);

            PdfPCell cell = new PdfPCell(
                    new Phrase("EMPLOYEE MANAGEMENT SYSTEM", titleFont));

            cell.setBackgroundColor(new BaseColor(0,102,204));
            cell.setBorder(0);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setPadding(15);

            header.addCell(cell);

            document.add(header);

            Paragraph p = new Paragraph("SALARY SLIP", headingFont);
            p.setAlignment(Element.ALIGN_CENTER);
            p.setSpacingAfter(20);

            document.add(p);
         // ==============================
            // Employee Information
            // ==============================

            PdfPTable empTable = new PdfPTable(2);
            empTable.setWidthPercentage(100);
            empTable.setSpacingBefore(10);
            empTable.setSpacingAfter(20);
            empTable.setWidths(new float[]{3, 5});

            PdfPCell headerCell = new PdfPCell(
                    new Phrase("EMPLOYEE INFORMATION", tableHeader));
            headerCell.setColspan(2);
            headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            headerCell.setBackgroundColor(new BaseColor(33, 150, 243));
            headerCell.setPadding(10);

            empTable.addCell(headerCell);

            empTable.addCell(new Phrase("Employee Name", headingFont));
            empTable.addCell(new Phrase(
                    payroll.getEmployee().getFirstName() + " " +
                    payroll.getEmployee().getLastName(), normalFont));

            empTable.addCell(new Phrase("Department", headingFont));
            empTable.addCell(new Phrase(
                    payroll.getEmployee().getDepartment().getDepartmentName(),
                    normalFont));

            empTable.addCell(new Phrase("Designation", headingFont));
            empTable.addCell(new Phrase(
                    payroll.getEmployee().getDesignation().getDesignationName(),
                    normalFont));

            empTable.addCell(new Phrase("Salary Month", headingFont));
            empTable.addCell(new Phrase(
                    payroll.getMonth() + " " + payroll.getYear(),
                    normalFont));

            empTable.addCell(new Phrase("Generated On", headingFont));
            empTable.addCell(new Phrase(
                    LocalDate.now().toString(),
                    normalFont));

            document.add(empTable);

            // ==============================
            // Salary Details
            // ==============================

            PdfPTable salaryTable = new PdfPTable(2);
            salaryTable.setWidthPercentage(100);
            salaryTable.setSpacingBefore(10);
            salaryTable.setWidths(new float[]{4, 2});

            PdfPCell salaryHeader = new PdfPCell(
                    new Phrase("SALARY DETAILS", tableHeader));

            salaryHeader.setColspan(2);
            salaryHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
            salaryHeader.setBackgroundColor(new BaseColor(76, 175, 80));
            salaryHeader.setPadding(10);

            salaryTable.addCell(salaryHeader);

            salaryTable.addCell(new Phrase("Basic Salary", tableData));
            salaryTable.addCell(new Phrase(
                    "₹ " + payroll.getBasicSalary(),
                    tableData));

            salaryTable.addCell(new Phrase("Allowances", tableData));
            salaryTable.addCell(new Phrase(
                    "₹ " + payroll.getAllowances(),
                    tableData));

            salaryTable.addCell(new Phrase("Deductions", tableData));
            salaryTable.addCell(new Phrase(
                    "₹ " + payroll.getDeductions(),
                    tableData));

            PdfPCell netLabel = new PdfPCell(
                    new Phrase("NET SALARY", headingFont));
            netLabel.setBackgroundColor(new BaseColor(232, 245, 233));

            PdfPCell netValue = new PdfPCell(
                    new Phrase("₹ " + payroll.getNetSalary(), greenFont));
            netValue.setBackgroundColor(new BaseColor(232, 245, 233));

            salaryTable.addCell(netLabel);
            salaryTable.addCell(netValue);

            document.add(salaryTable);
         // ==============================
            // Bank Details
            // ==============================

            document.add(new Paragraph(" "));
            document.add(new Paragraph("BANK DETAILS", headingFont));
            document.add(new Paragraph("Bank Name : State Bank of India", normalFont));
            document.add(new Paragraph("Payment Mode : Bank Transfer", normalFont));
            document.add(new Paragraph("Account Number : ********1234", normalFont));

            document.add(new Paragraph(" "));

            // ==============================
            // Signatures
            // ==============================

            PdfPTable signTable = new PdfPTable(2);
            signTable.setWidthPercentage(100);
            signTable.setSpacingBefore(40);

            PdfPCell employeeSign = new PdfPCell(
                    new Phrase(
                            "________________________\nEmployee Signature",
                            normalFont));

            employeeSign.setBorder(Rectangle.NO_BORDER);
            employeeSign.setHorizontalAlignment(Element.ALIGN_CENTER);

            PdfPCell hrSign = new PdfPCell(
                    new Phrase(
                            "________________________\nHR Manager Signature",
                            normalFont));

            hrSign.setBorder(Rectangle.NO_BORDER);
            hrSign.setHorizontalAlignment(Element.ALIGN_CENTER);

            signTable.addCell(employeeSign);
            signTable.addCell(hrSign);

            document.add(signTable);

            document.add(new Paragraph(" "));

            // ==============================
            // Footer
            // ==============================

            Paragraph footer = new Paragraph(
                    "This is a computer generated salary slip.\n"
                    + "Employee Management System © 2026",
                    FontFactory.getFont(
                            FontFactory.HELVETICA_OBLIQUE,
                            10,
                            BaseColor.GRAY));

            footer.setAlignment(Element.ALIGN_CENTER);
            footer.setSpacingBefore(20);

            document.add(footer);

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {

            throw new RuntimeException(e);

        }
    }
}