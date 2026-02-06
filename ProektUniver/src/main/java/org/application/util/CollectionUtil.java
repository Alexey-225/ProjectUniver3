package org.application.util;

import org.application.model.Student;
import org.application.model.Statistics;
import org.application.model.StudyProfile;
import org.application.model.University;

import java.util.*;
import java.util.stream.Collectors;

public class CollectionUtil {
    public List<Statistics> generateStatistics(List<Student> students, List<University> universities) {
        Map<StudyProfile, List<University>> universitiesByProfile = universities.stream()
                .collect(Collectors.groupingBy(University::getMainProfile));

        Map<StudyProfile, List<Student>> studentsByProfile = students.stream()
                .collect(Collectors.groupingBy(student -> {
                    Optional<University> university = universities.stream()
                            .filter(u -> u.getId().equals(student.getUniversityId()))
                            .findFirst();
                    return university.map(University::getMainProfile).orElse(null);
                }));

        List<Statistics> statistics = new ArrayList<>();
        for (StudyProfile profile : universitiesByProfile.keySet()) {
            List<University> profileUniversities = universitiesByProfile.get(profile);
            List<Student> profileStudents = studentsByProfile.getOrDefault(profile, Collections.emptyList());

            int studentCount = profileStudents.size();
            int universityCount = profileUniversities.size();
            List<String> universityNames = profileUniversities.stream()
                    .map(University::getFullName)
                    .collect(Collectors.toList());

            OptionalDouble avgExamScore = profileStudents.stream()
                    .mapToDouble(Student::getAvgExamScore)
                    .average();

            Statistics stat = new Statistics(profile, avgExamScore, studentCount, universityCount, universityNames);
            statistics.add(stat);
        }

        return statistics;
    }
}