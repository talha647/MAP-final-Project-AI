package com.example.myapplication.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;

import java.util.ArrayList;
import java.util.List;

public class AssistantViewModel extends AndroidViewModel {
    private final CareerRepository repository;

    public AssistantViewModel(@NonNull Application application) {
        super(application);
        repository = new CareerRepository(application);
    }

    public String askAssistant(String email, String query) {
        return askAssistantForCategory(email, null, query);
    }

    public String askAssistantForCategory(String email, String categoryName, String query) {
        String lowerQuery = query != null ? query.toLowerCase().trim() : "";
        List<Job> allJobs = repository.getAllJobs();
        UserProfileEntity profile = repository.getProfile(email);
        CareerAssessmentEntity assessment = repository.getAssessment(email);

        List<ScoredJob> scored = new ArrayList<>();
        for (Job j : allJobs) {
            if (categoryName == null || categoryName.isEmpty() || j.getCategory().equalsIgnoreCase(categoryName)) {
                CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, j);
                scored.add(new ScoredJob(j, res.overallMatch));
            }
        }
        scored.sort((a, b) -> Integer.compare(b.score, a.score));

        // If user asked about matching skills or best career or general category exploration
        if (lowerQuery.contains("match my skills") || lowerQuery.contains("best for me") || lowerQuery.contains("job") || lowerQuery.isEmpty()) {
            StringBuilder sb = new StringBuilder("Here are the best " + (categoryName != null ? categoryName : "matching") + " jobs for you, sorted by highest match compatibility:\n\n");
            int limit = Math.min(5, scored.size());
            for (int i = 0; i < limit; i++) {
                ScoredJob sj = scored.get(i);
                sb.append("• **").append(sj.job.getJobTitle()).append("** [").append(sj.job.getCategory())
                        .append("] — **").append(sj.score).append("% Match**\n")
                        .append("  Salary: $").append(sj.job.getSalaryMinimum()).append(" - $").append(sj.job.getSalaryMaximum()).append("/yr\n\n");
            }
            return sb.toString();
        }

        // If user asked about skills to learn
        else if (lowerQuery.contains("skills should i learn") || lowerQuery.contains("what skills")) {
            StringBuilder sb = new StringBuilder("To excel in " + (categoryName != null ? categoryName : "your chosen field") + ", recommended key skills to learn include:\n\n");
            if (!scored.isEmpty()) {
                Job topJob = scored.get(0).job;
                CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, topJob);
                if (res.missingSkills.isEmpty()) {
                    sb.append("• You already have strong core skills! Focus on practical projects in ").append(topJob.getCategory()).append(".");
                } else {
                    for (String ms : res.missingSkills) {
                        sb.append("• ").append(ms).append("\n");
                    }
                }
            } else {
                sb.append("• Core technical competencies, problem-solving, and practical project building.");
            }
            return sb.toString();
        }

        // If user asked about savings
        else if (lowerQuery.contains("better savings") || lowerQuery.contains("savings") || lowerQuery.contains("salary")) {
            scored.sort((a, b) -> Integer.compare(b.job.getEstimatedMonthlySavings(), a.job.getEstimatedMonthlySavings()));
            StringBuilder sb = new StringBuilder("Here are the top " + (categoryName != null ? categoryName : "career") + " options ranked by estimated monthly savings:\n\n");
            int limit = Math.min(4, scored.size());
            for (int i = 0; i < limit; i++) {
                Job j = scored.get(i).job;
                sb.append("• **").append(j.getJobTitle()).append("**\n  Monthly Savings: ~$").append(j.getEstimatedMonthlySavings())
                        .append(" (Income: $").append(j.getMonthlyIncomeEstimate())
                        .append(" - Expenses: $").append(j.getEstimatedMonthlyExpenses()).append(")\n\n");
            }
            return sb.toString();
        }

        // Fallback
        else {
            StringBuilder sb = new StringBuilder("Here are top recommendations in " + (categoryName != null ? categoryName : "our database") + " matching your query:\n\n");
            int count = 0;
            for (ScoredJob sj : scored) {
                if (sj.job.getJobTitle().toLowerCase().contains(lowerQuery) || sj.job.getDescription().toLowerCase().contains(lowerQuery)) {
                    sb.append("• **").append(sj.job.getJobTitle()).append("** — **").append(sj.score).append("% Match**\n");
                    count++;
                    if (count >= 4) break;
                }
            }
            if (count == 0) {
                return "Here is the top matching career for you in " + (categoryName != null ? categoryName : "general") + ":\n\n" +
                        "• **" + scored.get(0).job.getJobTitle() + "** — **" + scored.get(0).score + "% Match** ($" + scored.get(0).job.getYearlyIncomeEstimate() + "/yr)";
            }
            return sb.toString();
        }
    }

    private static class ScoredJob {
        Job job;
        int score;

        ScoredJob(Job job, int score) {
            this.job = job;
            this.score = score;
        }
    }
}
