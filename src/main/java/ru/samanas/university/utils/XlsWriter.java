package ru.samanas.university.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import ru.samanas.university.model.Statistics;

import java.io.FileOutputStream;
import java.util.List;

public class XlsWriter {

    public static void writeStatistics(List<Statistics> statistics, String fileName) {

        try (Workbook workbook = new XSSFWorkbook()) {

            Sheet sheet = workbook.createSheet("Statistics");

            Row header = sheet.createRow(0);

            header.createCell(0).setCellValue("Профиль");
            header.createCell(1).setCellValue("Средний балл");
            header.createCell(2).setCellValue("Количество студентов");
            header.createCell(3).setCellValue("Количество университетов");
            header.createCell(4).setCellValue("Университеты");

            int rowNum = 1;

            for (Statistics stat : statistics) {

                Row row = sheet.createRow(rowNum++);

                row.createCell(0).setCellValue(stat.getProfile().getProfileName());
                row.createCell(1).setCellValue(stat.getAvgExamScore());
                row.createCell(2).setCellValue(stat.getStudentCount());
                row.createCell(3).setCellValue(stat.getUniversityCount());
                row.createCell(4).setCellValue(stat.getUniversityNames());
            }

            FileOutputStream out = new FileOutputStream(fileName);
            workbook.write(out);
            out.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}