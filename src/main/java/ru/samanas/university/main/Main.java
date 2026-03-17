package ru.samanas.university.main;

import ru.samanas.university.model.*;

import ru.samanas.university.enums.StudentComparatorType;
import ru.samanas.university.enums.UniversityComparatorType;

import ru.samanas.university.utils.ComparatorUtils;
import ru.samanas.university.service.StatisticsService;
import ru.samanas.university.utils.XlsWriter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import ru.samanas.university.utils.XmlWriter.XmlWriter;
import ru.samanas.university.utils.JsonUtil.JsonUtil;

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        List<University> universities = new ArrayList<>();



        University university1 = new University()
                .setId("1")
                .setFullName("Московский Государственный Университет")
                .setShortName("МГУ")
                .setYearOfFoundation(1755)
                .setMainProfile(StudyProfile.COMPUTER_SCIENCE);

        University university2 = new University()
                .setId("2")
                .setFullName("Санкт-Петербургский Государственный Университет")
                .setShortName("СПБГУ")
                .setYearOfFoundation(1724)
                .setMainProfile(StudyProfile.ECONOMICS);


        universities.add(university1);
        universities.add(university2);



        students.add(new Student()
                .setFullName("Дмитрий Петрович")
                .setUniversityId("1")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(4.5f));

        students.add(new Student()
                .setFullName("Кирилл Киров")
                .setUniversityId("2")
                .setCurrentCourseNumber(3)
                .setAvgExamScore(3.7f));

        students.add(new Student()
                .setFullName("Леон Лермонтов")
                .setUniversityId("1")
                .setCurrentCourseNumber(2)
                .setAvgExamScore(4.9f));



        Comparator<Student> studentComparator =
                ComparatorUtils.getStudentComparator(StudentComparatorType.AVG_SCORE);

        Comparator<University> universityComparator =
                ComparatorUtils.getUniversityComparator(UniversityComparatorType.FULL_NAME);



        System.out.println("Студенты:");

        students.stream()
                .sorted(studentComparator)
                .forEach(System.out::println);



        System.out.println("\nУниверситеты:");

        universities.stream()
                .sorted(universityComparator)
                .forEach(System.out::println);



        List<Statistics> statistics =
                StatisticsService.collectStatistics(students, universities);



        XlsWriter.writeStatistics(statistics, "statistics.xlsx");


        System.out.println("\nФайл statistics.xlsx успешно создан!");


        XmlWriter.write(new Students(students), "students.xml");


        JsonUtil.write(students, "students.json");


        JsonUtil.write(statistics, "statistics.json");
    }
}