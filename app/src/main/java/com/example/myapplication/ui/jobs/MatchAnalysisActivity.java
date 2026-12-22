package com.example.myapplication.ui.jobs;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;

import java.util.List;
import java.util.concurrent.Executors;

public class MatchAnalysisActivity extends AppCompatActivity {
    private CareerRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_match_analysis);

        String jobId = getIntent().getStringExtra("job_id");
        String tempEmail = getIntent().getStringExtra("user_email");
        if (tempEmail == null) tempEmail = "default@user.com";
        final String userEmail = tempEmail;

        repository = new CareerRepository(this);

        TextView tvMatchPercentage = findViewById(R.id.tvMatchPercentage);
        TextView tvJobTitleMatch = findViewById(R.id.tvJobTitleMatch);
        TextView tvBreakdownDetails = findViewById(R.id.tvBreakdownDetails);
        TextView tvFinancialSummary = findViewById(R.id.tvFinancialSummary);
        TextView tvWhyMatches = findViewById(R.id.tvWhyMatches);
        TextView tvSkillsAndRoadmap = findViewById(R.id.tvSkillsAndRoadmap);

        Executors.newSingleThreadExecutor().execute(() -> {
            Job job = repository.getJobById(jobId);
            UserProfileEntity profile = repository.getProfile(userEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(userEmail);

            if (job != null) {
                CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, job);

                runOnUiThread(() -> {
                    tvJobTitleMatch.setText(job.getJobTitle() + " • " + job.getCategory());
                    tvMatchPercentage.setText(res.overallMatch + "%");

                    tvBreakdownDetails.setText(String.format(
                            "• Interest Match: %d%%\n• Skills Match: %d%%\n• Education Match: %d%%\n• Experience Match: %d%%\n• Work Style Match: %d%%\n• Category Match: %d%%",
                            res.interestMatch, res.skillsMatch, res.educationMatch,
                            res.experienceMatch, res.workStyleMatch, res.categoryMatch
                    ));

                    tvFinancialSummary.setText(String.format(
                            "Monthly Income Estimate: $%d\nEstimated Monthly Expenses: $%d\nEstimated Monthly Savings: $%d\nYearly Income: $%d",
                            job.getMonthlyIncomeEstimate(), job.getEstimatedMonthlyExpenses(),
                            job.getEstimatedMonthlySavings(), job.getYearlyIncomeEstimate()
                    ));

                    StringBuilder why = new StringBuilder();
                    for (String r : res.matchReasons) {
                        why.append("• ").append(r).append("\n");
                    }
                    if (why.length() == 0) why.append("• Strong alignment across core career attributes.");
                    tvWhyMatches.setText(why.toString().trim());

                    StringBuilder skillsAndRoadmap = new StringBuilder();
                    skillsAndRoadmap.append("Missing Skills to Learn:\n");
                    if (res.missingSkills.isEmpty()) {
                        skillsAndRoadmap.append("• None! You have all required skills.\n\n");
                    } else {
                        for (String ms : res.missingSkills) {
                            skillsAndRoadmap.append("• ").append(ms).append("\n");
                        }
                        skillsAndRoadmap.append("\n");
                    }

                    skillsAndRoadmap.append("Career Roadmap Steps:\n");
                    List<String> roadmap = job.getCareerRoadmap();
                    if (roadmap != null) {
                        int step = 1;
                        for (String rm : roadmap) {
                            skillsAndRoadmap.append(step++).append(". ").append(rm).append("\n");
                        }
                    }

                    tvSkillsAndRoadmap.setText(skillsAndRoadmap.toString().trim());
                });
            }
        });
    }
}
