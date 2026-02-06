package org.application.model;

import java.util.List;
import java.util.OptionalDouble;

public class Statistics {
    private StudyProfile profile;
    private OptionalDouble avgExamScore;
    private int studentCount;
    private int universityCount;
    private List<String> universityNames;

    // Конструктор
    public Statistics(StudyProfile profile, OptionalDouble avgExamScore, int studentCount, int universityCount, List<String> universityNames) {
        this.profile = profile;
        this.avgExamScore = avgExamScore;
        this.studentCount = studentCount;
        this.universityCount = universityCount;
        this.universityNames = universityNames;
    }

    // Геттеры и сеттеры
    public StudyProfile getProfile() {
        return profile;
    }

    public void setProfile(StudyProfile profile) {
        this.profile = profile;
    }

    public OptionalDouble getAvgExamScore() {
        return avgExamScore;
    }

    public void setAvgExamScore(OptionalDouble avgExamScore) {
        this.avgExamScore = avgExamScore;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public int getUniversityCount() {
        return universityCount;
    }

    public void setUniversityCount(int universityCount) {
        this.universityCount = universityCount;
    }

    public List<String> getUniversityNames() {
        return universityNames;
    }

    public void setUniversityNames(List<String> universityNames) {
        this.universityNames = universityNames;
    }

    @Override
    public String toString() {
        return "Statistics{" +
                "profile=" + profile +
                ", avgExamScore=" + avgExamScore +
                ", studentCount=" + studentCount +
                ", universityCount=" + universityCount +
                ", universityNames=" + universityNames +
                '}';
    }
}