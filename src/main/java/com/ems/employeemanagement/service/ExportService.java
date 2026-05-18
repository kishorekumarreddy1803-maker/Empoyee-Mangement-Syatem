package com.ems.employeemanagement.service;

import com.ems.employeemanagement.entity.Employee;
import com.ems.employeemanagement.repository.EmployeeRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ExportService {

    private final EmployeeRepository employeeRepository;

    public ExportService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public byte[] exportEmployeesToPdf() throws Exception {
        List<Employee> employees = employeeRepository.findAll();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, out);

        document.open();
        Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Paragraph title = new Paragraph("Employee Report", fontTitle);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);
        table.addCell(new PdfPCell(new Phrase("ID")));
        table.addCell(new PdfPCell(new Phrase("Name")));
        table.addCell(new PdfPCell(new Phrase("Department")));
        table.addCell(new PdfPCell(new Phrase("Designation")));
        table.addCell(new PdfPCell(new Phrase("Email")));

        for (Employee e : employees) {
            table.addCell(e.getEmployeeId());
            table.addCell(e.getFirstName() + " " + e.getLastName());
            table.addCell(e.getDepartment() != null ? e.getDepartment().getName() : "N/A");
            table.addCell(e.getDesignation());
            table.addCell(e.getEmail());
        }

        document.add(table);
        document.close();
        return out.toByteArray();
    }

    public byte[] exportEmployeesToExcel() throws Exception {
        List<Employee> employees = employeeRepository.findAll();
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Employees");

        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("ID");
        headerRow.createCell(1).setCellValue("First Name");
        headerRow.createCell(2).setCellValue("Last Name");
        headerRow.createCell(3).setCellValue("Department");
        headerRow.createCell(4).setCellValue("Designation");
        headerRow.createCell(5).setCellValue("Email");

        int rowIdx = 1;
        for (Employee e : employees) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(e.getEmployeeId());
            row.createCell(1).setCellValue(e.getFirstName());
            row.createCell(2).setCellValue(e.getLastName());
            row.createCell(3).setCellValue(e.getDepartment() != null ? e.getDepartment().getName() : "N/A");
            row.createCell(4).setCellValue(e.getDesignation());
            row.createCell(5).setCellValue(e.getEmail());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        workbook.write(out);
        workbook.close();
        return out.toByteArray();
    }
}
