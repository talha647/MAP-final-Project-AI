package com.example.myapplication.ml;

import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.model.Job;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CareerMatchingEngine {

    public static class MatchResult {
        public int overallMatch;
        public int interestMatch;
        public int skillsMatch;
        public int educationMatch;
        public int experienceMatch;
        public int workStyleMatch;
        public int categoryMatch;
        public List<String> matchReasons;
        public List<String> missingSkills;
        public List<String> improvementTips;

        public MatchResult() {
            matchReasons = new ArrayList<>();
            missingSkills = new ArrayList<>();
            improvementTips = new ArrayList<>();
        }
    }

    public static MatchResult calculateMatch(UserProfileEntity profile, CareerAssessmentEntity assessment, Job job) {
        MatchResult result = new MatchResult();

        if (profile == null && assessment == null) {
            // Default baseline if no profile/assessment
            result.overallMatch = 50;
            result.interestMatch = 50;
            result.skillsMatch = 50;
            result.educationMatch = 50;
            result.experienceMatch = 50;
            result.workStyleMatch = 50;
            result.categoryMatch = 50;
            result.matchReasons.add("Complete your profile and career assessment to get personalized AI matching.");
            return result;
        }

        // 1. Category Match (Weight: 15%)
        int catScore = 50;
        if (profile != null && profile.getPreferredCategory() != null && !profile.getPreferredCategory().isEmpty()) {
            if (profile.getPreferredCategory().equalsIgnoreCase(job.getCategory())) {
                catScore = 100;
                result.matchReasons.add("Matches your preferred career category (" + job.getCategory() + ").");
            } else {
                catScore = 40;
            }
        }
        result.categoryMatch = catScore;

        // 2. Skills Match (Weight: 30%)
        int skillScore = 40;
        Set<String> userSkillsSet = new HashSet<>();
        if (profile != null && profile.getSkills() != null) {
            String[] skillsArr = profile.getSkills().split(",");
            for (String s : skillsArr) {
                userSkillsSet.add(s.trim().toLowerCase());
            }
        }

        List<String> requiredSkills = job.getRequiredSkills();
        int matchedCount = 0;
        List<String> missing = new ArrayList<>();

        if (requiredSkills != null && !requiredSkills.isEmpty()) {
            for (String req : requiredSkills) {
                if (userSkillsSet.contains(req.toLowerCase())) {
                    matchedCount++;
                } else {
                    missing.add(req);
                }
            }
            skillScore = (int) (((double) matchedCount / requiredSkills.size()) * 100);
            if (skillScore < 30) skillScore = 30; // floor
        } else {
            skillScore = 75;
        }
        result.skillsMatch = skillScore;
        result.missingSkills = missing;

        if (matchedCount > 0) {
            result.matchReasons.add("You already possess " + matchedCount + " of the required skills for this role.");
        } else {
            result.improvementTips.add("Consider learning key skills such as " + (requiredSkills.isEmpty() ? "general competencies" : requiredSkills.get(0)) + ".");
        }

        // 3. Interest Match / Assessment Match (Weight: 20%)
        int interestScore = 60;
        if (assessment != null) {
            boolean matchesInterest = false;
            String cat = job.getCategory();
            if (cat.contains("Computer") && assessment.isPreferComputer()) { matchesInterest = true; }
            else if (cat.contains("Engineering") && assessment.isPreferEngineering()) { matchesInterest = true; }
            else if (cat.contains("Medical") && assessment.isPreferMedical()) { matchesInterest = true; }
            else if (cat.contains("Physical") && assessment.isPreferPhysical()) { matchesInterest = true; }
            else if (cat.contains("Creative") && assessment.isPreferCreative()) { matchesInterest = true; }
            else if (cat.contains("Media") && assessment.isPreferCommunication()) { matchesInterest = true; }
            else if (cat.contains("Science") && assessment.isPreferAnalytical()) { matchesInterest = true; }
            else if (cat.contains("Management") && assessment.isPreferManagement()) { matchesInterest = true; }

            if (matchesInterest) {
                interestScore = 95;
                result.matchReasons.add("Aligns strongly with your stated career assessment preferences.");
            } else {
                interestScore = 55;
            }
        }
        result.interestMatch = interestScore;

        // 4. Education Match (Weight: 15%)
        int eduScore = 70;
        if (profile != null && profile.getEducation() != null) {
            if (profile.getEducation().toLowerCase().contains("bachelor") || profile.getEducation().toLowerCase().contains("master") || profile.getEducation().toLowerCase().contains("phd")) {
                eduScore = 90;
                result.matchReasons.add("Your educational background meets or exceeds the requirements.");
            } else {
                eduScore = 60;
            }
        }
        result.educationMatch = eduScore;

        // 5. Experience Match (Weight: 10%)
        int expScore = 70;
        if (profile != null && profile.getExperience() != null) {
            expScore = 85;
            result.matchReasons.add("Your experience level aligns well with expectations for this position.");
        }
        result.experienceMatch = expScore;

        // 6. Work-Style Match (Weight: 10%)
        int workStyleScore = 70;
        if (assessment != null && assessment.isPreferRemote() && job.isRemoteAvailable()) {
            workStyleScore = 100;
            result.matchReasons.add("Supports remote work as per your preference.");
        } else if (assessment != null && !assessment.isPreferRemote() && !job.isRemoteAvailable()) {
            workStyleScore = 90;
            result.matchReasons.add("On-site / field work matches your work-style preference.");
        }
        result.workStyleMatch = workStyleScore;

        // Calculate Weighted Overall Match %
        double overall = (catScore * 0.15) +
                (skillScore * 0.30) +
                (interestScore * 0.20) +
                (eduScore * 0.15) +
                (expScore * 0.10) +
                (workStyleScore * 0.10);

        result.overallMatch = (int) Math.round(overall);
        if (result.overallMatch > 98) result.overallMatch = 98;
        if (result.overallMatch < 35) result.overallMatch = 35;

        // Populate Improvement Tips
        if (!result.missingSkills.isEmpty()) {
            result.improvementTips.add("To boost your match score, enroll in recommended courses for: " + String.join(", ", result.missingSkills));
        }
        result.improvementTips.add("Build 2-3 portfolio projects demonstrating practical application of " + job.getCategory() + ".");

        return result;
    }
}
