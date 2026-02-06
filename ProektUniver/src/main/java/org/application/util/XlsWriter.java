package org.application.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.application.model.Statistics;

public class XlsWriter {
    public void writeToExcel(List<Statistics> statistics, String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Statistics");

        // Создание заголовков
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 14);
        headerStyle.setFont(headerFont);

        headerRow.createCell(0).setCellValue("Profile");
        headerRow.createCell(1).setCellValue("Avg Exam Score");
        headerRow.createCell(2).setCellValue("Student Count");
        headerRow.createCell(3).setCellValue("University Count");
        headerRow.createCell(4).setCellValue("University Names");

        // Заполнение данных
        int rowNum = 1;
        for (Statistics stat : statistics) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(stat.getProfile().getProfileName());
            row.createCell(1).setCellValue(stat.getAvgExamScore().isPresent() ? stat.getAvgExamScore().getAsDouble() : 0.0);
            row.createCell(2).setCellValue(stat.getStudentCount());
            row.createCell(3).setCellValue(stat.getUniversityCount());
            row.createCell(4).setCellValue(String.join(", ", stat.getUniversityNames()));
        }

        // Запись в файл
        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        }
    }
}