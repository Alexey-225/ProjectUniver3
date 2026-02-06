package org.application.main;

import org.application.model.Student;
import org.application.model.Statistics;
import org.application.model.University;
import org.application.util.CollectionUtil;
import org.application.util.ExcelReader;
import org.application.util.XlsWriter;

import java.io.IOException;
import java.util.List;

public class App {
    public static void main(String[] args) {
        try {
            // Читаем файлы
            List<Student> students = ExcelReader.readStudentsFromExcel("src/main/resources/universityInfo.xlsx");
            List<University> universities = ExcelReader.readUniversitiesFromExcel("src/main/resources/universityInfo.xlsx");

            // Обработка статистики
            CollectionUtil collectionUtil = new CollectionUtil();
            List<Statistics> statistics = collectionUtil.generateStatistics(students, universities);

            // Генерация XLSX-файла
            XlsWriter xlsWriter = new XlsWriter();
            xlsWriter.writeToExcel(statistics, "statistics.xlsx");

            System.out.println("Файл statistics.xlsx успешно создан.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}