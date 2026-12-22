package com.example.myapplication.ui.jobs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.assistant.LocalAiAssistantActivity;

import java.util.concurrent.Executors;

public class JobDetailActivity extends AppCompatActivity {
    private CareerRepository repository;
    private Job job;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_detail);

        String jobId = getIntent().getStringExtra("job_id");
        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);

        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvCategory = findViewById(R.id.tvDetailCategory);
        TextView tvDesc = findViewById(R.id.tvDetailDescription);
        TextView tvMatchOverall = findViewById(R.id.tvMatchOverall);
        TextView tvMatchBreakdown = findViewById(R.id.tvMatchBreakdown);
        TextView tvMatchExplanation = findViewById(R.id.tvMatchExplanation);
        TextView tvFinancial = findViewById(R.id.tvDetailFinancial);
        TextView tvRoadmap = findViewById(R.id.tvDetailRoadmap);
        Button btnFavorite = findViewById(R.id.btnDetailFavorite);
        Button btnCheckMatch = findViewById(R.id.btnCheckMatch);

        Executors.newSingleThreadExecutor().execute(() -> {
            job = repository.getJobById(jobId);
            UserProfileEntity profile = repository.getProfile(userEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(userEmail);

            if (job != null) {
                CareerMatchingEngine.MatchResult matchResult = CareerMatchingEngine.calculateMatch(profile, assessment, job);

                runOnUiThread(() -> {
                    tvTitle.setText(job.getJobTitle());
                    tvCategory.setText(job.getCategory() + " • " + job.getDepartment());
                    tvDesc.setText(job.getDescription() + "\n\nRequired Education: " + job.getRequiredEducation() + "\nRequired Skills: " + job.getRequiredSkills());

                    tvMatchOverall.setText("Overall Match: " + matchResult.overallMatch + "%");
                    tvMatchBreakdown.setText(String.format("Interests: %d%% | Skills: %d%% | Education: %d%%\nExperience: %d%% | Work-Style: %d%% | Category: %d%%",
                            matchResult.interestMatch, matchResult.skillsMatch, matchResult.educationMatch,
                            matchResult.experienceMatch, matchResult.workStyleMatch, matchResult.categoryMatch));

                    tvMatchExplanation.setText("Why this matches: " + String.join("; ", matchResult.matchReasons) +
                            "\n\nMissing Skills: " + (matchResult.missingSkills.isEmpty() ? "None!" : String.join(", ", matchResult.missingSkills)) +
                            "\n\nHow to Improve: " + String.join("; ", matchResult.improvementTips));

                    tvFinancial.setText("Monthly Income Estimate: $" + job.getMonthlyIncomeEstimate() +
                            "\nYearly Income Estimate: $" + job.getYearlyIncomeEstimate() +
                            "\nEstimated Monthly Expenses: $" + job.getEstimatedMonthlyExpenses() +
                            "\nEstimated Monthly Savings: $" + job.getEstimatedMonthlySavings());

                    tvRoadmap.setText(String.join("\n↓\n", job.getCareerRoadmap()));
                });
            }
        });

        btnFavorite.setOnClickListener(v -> {
            if (job != null) {
                repository.addFavorite(userEmail, job.getJobId(), () -> {
                    runOnUiThread(() -> {
                        Toast.makeText(this, "Career Chosen & Added to Favorites!", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(JobDetailActivity.this, LocalAiAssistantActivity.class);
                        intent.putExtra("user_email", userEmail);
                        intent.putExtra("favorited_job_title", job.getJobTitle());
                        startActivity(intent);
                        finish();
                    });
                });
            }
        });

        btnCheckMatch.setOnClickListener(v -> {
            if (job != null) {
                Intent intent = new Intent(JobDetailActivity.this, MatchAnalysisActivity.class);
                intent.putExtra("job_id", job.getJobId());
                intent.putExtra("user_email", userEmail);
                startActivity(intent);
            }
        });
    }
}
