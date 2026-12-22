package com.example.myapplication.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "career_assessments")
public class CareerAssessmentEntity {
    @PrimaryKey
    @NonNull
    private String email;
    private boolean preferComputer;
    private boolean preferEngineering;
    private boolean preferMedical;
    private boolean preferPhysical;
    private boolean preferCreative;
    private boolean preferCommunication;
    private boolean preferAnalytical;
    private boolean preferManagement;
    private boolean preferRemote;
    private String educationLevel;
    private int experienceYears;
    private int expectedIncomeRange;

    public CareerAssessmentEntity(@NonNull String email, boolean preferComputer, boolean preferEngineering, boolean preferMedical, boolean preferPhysical, boolean preferCreative, boolean preferCommunication, boolean preferAnalytical, boolean preferManagement, boolean preferRemote, String educationLevel, int experienceYears, int expectedIncomeRange) {
        this.email = email;
        this.preferComputer = preferComputer;
        this.preferEngineering = preferEngineering;
        this.preferMedical = preferMedical;
        this.preferPhysical = preferPhysical;
        this.preferCreative = preferCreative;
        this.preferCommunication = preferCommunication;
        this.preferAnalytical = preferAnalytical;
        this.preferManagement = preferManagement;
        this.preferRemote = preferRemote;
        this.educationLevel = educationLevel;
        this.experienceYears = experienceYears;
        this.expectedIncomeRange = expectedIncomeRange;
    }

    @NonNull
    public String getEmail() { return email; }
    public void setEmail(@NonNull String email) { this.email = email; }

    public boolean isPreferComputer() { return preferComputer; }
    public void setPreferComputer(boolean preferComputer) { this.preferComputer = preferComputer; }

    public boolean isPreferEngineering() { return preferEngineering; }
    public void setPreferEngineering(boolean preferEngineering) { this.preferEngineering = preferEngineering; }

    public boolean isPreferMedical() { return preferMedical; }
    public void setPreferMedical(boolean preferMedical) { this.preferMedical = preferMedical; }

    public boolean isPreferPhysical() { return preferPhysical; }
    public void setPreferPhysical(boolean preferPhysical) { this.preferPhysical = preferPhysical; }

    public boolean isPreferCreative() { return preferCreative; }
    public void setPreferCreative(boolean preferCreative) { this.preferCreative = preferCreative; }

    public boolean isPreferCommunication() { return preferCommunication; }
    public void setPreferCommunication(boolean preferCommunication) { this.preferCommunication = preferCommunication; }

    public boolean isPreferAnalytical() { return preferAnalytical; }
    public void setPreferAnalytical(boolean preferAnalytical) { this.preferAnalytical = preferAnalytical; }

    public boolean isPreferManagement() { return preferManagement; }
    public void setPreferManagement(boolean preferManagement) { this.preferManagement = preferManagement; }

    public boolean isPreferRemote() { return preferRemote; }
    public void setPreferRemote(boolean preferRemote) { this.preferRemote = preferRemote; }

    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }

    public int getExpectedIncomeRange() { return expectedIncomeRange; }
    public void setExpectedIncomeRange(int expectedIncomeRange) { this.expectedIncomeRange = expectedIncomeRange; }
}
