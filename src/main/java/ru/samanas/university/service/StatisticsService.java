package ru.samanas.university.service;

import ru.samanas.university.model.Statistics;
import ru.samanas.university.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class StatisticsService {

    public static List<Statistics> collectStatistics(
            List<Student> students,
            List<University> universities) {

        List<Statistics> result = new ArrayList<>();

        for (StudyProfile profile : StudyProfile.values()) {

            List<University> profileUniversities = universities.stream()
                    .filter(u -> u.getMainProfile() == profile)
                    .toList();

            if (profileUniversities.isEmpty()) {
                continue;
            }

            Set<String> universityIds = profileUniversities.stream()
                    .map(University::getId)
                    .collect(Collectors.toSet());

            List<Student> profileStudents = students.stream()
                    .filter(s -> universityIds.contains(s.getUniversityId()))
                    .toList();

            Statistics stat = new Statistics();

            stat.setProfile(profile);
            stat.setStudentCount(profileStudents.size());
            stat.setUniversityCount(profileUniversities.size());

            double avgScore = profileStudents.stream()
                    .mapToDouble(Student::getAvgExamScore)
                    .average()
                    .orElse(0);

            stat.setAvgExamScore(avgScore);

            String universityNames = profileUniversities.stream()
                    .map(University::getFullName)
                    .collect(Collectors.joining(", "));

            stat.setUniversityNames(universityNames);

            result.add(stat);
        }

        return result;
    }
}