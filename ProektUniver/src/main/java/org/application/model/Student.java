package org.application.model;

import com.google.gson.annotations.SerializedName;

public class Student {
    @SerializedName("full_name")
    private String fullName;

    @SerializedName("university_id")
    private String universityId;

    @SerializedName("course_number")
    private int currentCourseNumber;

    @SerializedName("avg_exam_score")
    private float avgExamScore;

    @SerializedName("is_international")
    private boolean isInternational;

    // Конструктор по умолчанию
    public Student() {}

    // Конструктор с параметрами
    public Student(String fullName, String universityId, int currentCourseNumber,
                   float avgExamScore, boolean isInternational) {
        this.fullName = fullName;
        this.universityId = universityId;
        this.currentCourseNumber = currentCourseNumber;
        this.avgExamScore = avgExamScore;
        this.isInternational = isInternational;
    }

    // Геттеры и сеттеры
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getUniversityId() { return universityId; }
    public void setUniversityId(String universityId) { this.universityId = universityId; }

    public int getCurrentCourseNumber() { return currentCourseNumber; }
    public void setCurrentCourseNumber(int currentCourseNumber) { this.currentCourseNumber = currentCourseNumber; }

    public float getAvgExamScore() { return avgExamScore; }
    public void setAvgExamScore(float avgExamScore) { this.avgExamScore = avgExamScore; }

    public boolean isInternational() { return isInternational; }
    public void setInternational(boolean international) { isInternational = international; }

    // Переопределённый метод toString()
    @Override
    public String toString() {
        return "Student{" +
                "fullName='" + fullName + '\'' +
                ", universityId='" + universityId + '\'' +
                ", currentCourseNumber=" + currentCourseNumber +
                ", avgExamScore=" + avgExamScore +
                ", isInternational=" + isInternational +
                '}';
    }
}