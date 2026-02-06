package org.application.model;

import com.google.gson.annotations.SerializedName;

public class University {

    @SerializedName("id")
    private String id;

    @SerializedName("full_name")
    private String fullName;

    @SerializedName("short_name")
    private String shortName;

    @SerializedName("year_of_foundation")
    private int yearOfFoundation;

    @SerializedName("main_profile")
    private StudyProfile mainProfile;

    @SerializedName("address")
    private String address;

    @SerializedName("budget_allocation")
    private long budgetAllocation;

    // Конструктор по умолчанию
    public University() {}

    // Конструктор с параметрами
    public University(String id, String fullName, String shortName, int yearOfFoundation,
                      StudyProfile mainProfile, String address, long budgetAllocation) {
        this.id = id;
        this.fullName = fullName;
        this.shortName = shortName;
        this.yearOfFoundation = yearOfFoundation;
        this.mainProfile = mainProfile;
        this.address = address;
        this.budgetAllocation = budgetAllocation;
    }

    // Геттеры и сеттеры
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public int getYearOfFoundation() { return yearOfFoundation; }
    public void setYearOfFoundation(int yearOfFoundation) { this.yearOfFoundation = yearOfFoundation; }

    public StudyProfile getMainProfile() { return mainProfile; }
    public void setMainProfile(StudyProfile mainProfile) { this.mainProfile = mainProfile; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public long getBudgetAllocation() { return budgetAllocation; }
    public void setBudgetAllocation(long budgetAllocation) { this.budgetAllocation = budgetAllocation; }

    // Переопределённый метод toString()
    @Override
    public String toString() {
        return "University{" +
                "id='" + id + '\'' +
                ", fullName='" + fullName + '\'' +
                ", shortName='" + shortName + '\'' +
                ", yearOfFoundation=" + yearOfFoundation +
                ", mainProfile=" + mainProfile.getProfileName() +
                ", address='" + address + '\'' +
                ", budgetAllocation=" + budgetAllocation +
                '}';
    }
}