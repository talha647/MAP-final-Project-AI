package com.example.myapplication.model;

import java.io.Serializable;
import java.util.List;

public class Job implements Serializable {
    private String jobId;
    private String jobTitle;
    private String category;
    private String department;
    private String description;
    private String requiredEducation;
    private List<String> requiredSkills;
    private List<String> optionalSkills;
    private String experienceLevel;
    private int salaryMinimum;
    private int salaryMaximum;
    private int monthlyIncomeEstimate;
    private int yearlyIncomeEstimate;
    private int estimatedMonthlyExpenses;
    private int estimatedMonthlySavings;
    private String workEnvironment;
    private String workType;
    private boolean remoteAvailable;
    private int physicalWorkLevel;
    private int technicalLevel;
    private int communicationLevel;
    private int creativityLevel;
    private int analyticalLevel;
    private int managementLevel;
    private int stressLevel;
    private String growthPotential;
    private String demandLevel;
    private String careerDifficulty;
    private List<String> relatedJobs;
    private List<String> recommendedCourses;
    private List<String> careerRoadmap;

    public Job() {}

    // Getters and Setters
    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getRequiredEducation() { return requiredEducation; }
    public void setRequiredEducation(String requiredEducation) { this.requiredEducation = requiredEducation; }

    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }

    public List<String> getOptionalSkills() { return optionalSkills; }
    public void setOptionalSkills(List<String> optionalSkills) { this.optionalSkills = optionalSkills; }

    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }

    public int getSalaryMinimum() { return salaryMinimum; }
    public void setSalaryMinimum(int salaryMinimum) { this.salaryMinimum = salaryMinimum; }

    public int getSalaryMaximum() { return salaryMaximum; }
    public void setSalaryMaximum(int salaryMaximum) { this.salaryMaximum = salaryMaximum; }

    public int getMonthlyIncomeEstimate() { return monthlyIncomeEstimate; }
    public void setMonthlyIncomeEstimate(int monthlyIncomeEstimate) { this.monthlyIncomeEstimate = monthlyIncomeEstimate; }

    public int getYearlyIncomeEstimate() { return yearlyIncomeEstimate; }
    public void setYearlyIncomeEstimate(int yearlyIncomeEstimate) { this.yearlyIncomeEstimate = yearlyIncomeEstimate; }

    public int getEstimatedMonthlyExpenses() { return estimatedMonthlyExpenses; }
    public void setEstimatedMonthlyExpenses(int estimatedMonthlyExpenses) { this.estimatedMonthlyExpenses = estimatedMonthlyExpenses; }

    public int getEstimatedMonthlySavings() { return estimatedMonthlySavings; }
    public void setEstimatedMonthlySavings(int estimatedMonthlySavings) { this.estimatedMonthlySavings = estimatedMonthlySavings; }

    public String getWorkEnvironment() { return workEnvironment; }
    public void setWorkEnvironment(String workEnvironment) { this.workEnvironment = workEnvironment; }

    public String getWorkType() { return workType; }
    public void setWorkType(String workType) { this.workType = workType; }

    public boolean isRemoteAvailable() { return remoteAvailable; }
    public void setRemoteAvailable(boolean remoteAvailable) { this.remoteAvailable = remoteAvailable; }

    public int getPhysicalWorkLevel() { return physicalWorkLevel; }
    public void setPhysicalWorkLevel(int physicalWorkLevel) { this.physicalWorkLevel = physicalWorkLevel; }

    public int getTechnicalLevel() { return technicalLevel; }
    public void setTechnicalLevel(int technicalLevel) { this.technicalLevel = technicalLevel; }

    public int getCommunicationLevel() { return communicationLevel; }
    public void setCommunicationLevel(int communicationLevel) { this.communicationLevel = communicationLevel; }

    public int getCreativityLevel() { return creativityLevel; }
    public void setCreativityLevel(int creativityLevel) { this.creativityLevel = creativityLevel; }

    public int getAnalyticalLevel() { return analyticalLevel; }
    public void setAnalyticalLevel(int analyticalLevel) { this.analyticalLevel = analyticalLevel; }

    public int getManagementLevel() { return managementLevel; }
    public void setManagementLevel(int managementLevel) { this.managementLevel = managementLevel; }

    public int getStressLevel() { return stressLevel; }
    public void setStressLevel(int stressLevel) { this.stressLevel = stressLevel; }

    public String getGrowthPotential() { return growthPotential; }
    public void setGrowthPotential(String growthPotential) { this.growthPotential = growthPotential; }

    public String getDemandLevel() { return demandLevel; }
    public void setDemandLevel(String demandLevel) { this.demandLevel = demandLevel; }

    public String getCareerDifficulty() { return careerDifficulty; }
    public void setCareerDifficulty(String careerDifficulty) { this.careerDifficulty = careerDifficulty; }

    public List<String> getRelatedJobs() { return relatedJobs; }
    public void setRelatedJobs(List<String> relatedJobs) { this.relatedJobs = relatedJobs; }

    public List<String> getRecommendedCourses() { return recommendedCourses; }
    public void setRecommendedCourses(List<String> recommendedCourses) { this.recommendedCourses = recommendedCourses; }

    public List<String> getCareerRoadmap() { return careerRoadmap; }
    public void setCareerRoadmap(List<String> careerRoadmap) { this.careerRoadmap = careerRoadmap; }
}
