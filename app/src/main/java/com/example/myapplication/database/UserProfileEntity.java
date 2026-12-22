package com.example.myapplication.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profiles")
public class UserProfileEntity {
    @PrimaryKey
    @NonNull
    private String email;
    private String name;
    private int age;
    private String gender;
    private String education;
    private String degree;
    private String skills; // comma separated or JSON
    private String experience;
    private String interests;
    private String preferredCategory;
    private int expectedIncome;
    private String location;
    private String profileImagePath;
    private String careerGoals;

    public UserProfileEntity(@NonNull String email, String name, int age, String gender, String education, String degree, String skills, String experience, String interests, String preferredCategory, int expectedIncome, String location, String profileImagePath, String careerGoals) {
        this.email = email;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.education = education;
        this.degree = degree;
        this.skills = skills;
        this.experience = experience;
        this.interests = interests;
        this.preferredCategory = preferredCategory;
        this.expectedIncome = expectedIncome;
        this.location = location;
        this.profileImagePath = profileImagePath;
        this.careerGoals = careerGoals;
    }

    @NonNull
    public String getEmail() { return email; }
    public void setEmail(@NonNull String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getInterests() { return interests; }
    public void setInterests(String interests) { this.interests = interests; }

    public String getPreferredCategory() { return preferredCategory; }
    public void setPreferredCategory(String preferredCategory) { this.preferredCategory = preferredCategory; }

    public int getExpectedIncome() { return expectedIncome; }
    public void setExpectedIncome(int expectedIncome) { this.expectedIncome = expectedIncome; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getProfileImagePath() { return profileImagePath; }
    public void setProfileImagePath(String profileImagePath) { this.profileImagePath = profileImagePath; }

    public String getCareerGoals() { return careerGoals; }
    public void setCareerGoals(String careerGoals) { this.careerGoals = careerGoals; }
}
