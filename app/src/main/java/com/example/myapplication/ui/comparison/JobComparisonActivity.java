package com.example.myapplication.ui.comparison;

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

public class JobComparisonActivity extends AppCompatActivity {
    private CareerRepository repository;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_comparison);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);
        TextView tvComparison = findViewById(R.id.tvComparisonContent);

        Executors.newSingleThreadExecutor().execute(() -> {
            List<Job> allJobs = repository.getAllJobs();
            UserProfileEntity profile = repository.getProfile(userEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(userEmail);

            if (allJobs != null && allJobs.size() >= 2) {
                Job j1 = allJobs.get(0);
                Job j2 = allJobs.get(1);

                CareerMatchingEngine.MatchResult m1 = CareerMatchingEngine.calculateMatch(profile, assessment, j1);
                CareerMatchingEngine.MatchResult m2 = CareerMatchingEngine.calculateMatch(profile, assessment, j2);

                String comparisonText = String.format(
                        "COMPARISON ANALYSIS:\n\n" +
                                "1. %s [%s]\n" +
                                "   • Overall Match: %d%%\n" +
                                "   • Yearly Salary: $%d\n" +
                                "   • Monthly Savings: $%d\n" +
                                "   • Difficulty: %s\n" +
                                "   • Remote Available: %s\n\n" +
                                "VS\n\n" +
                                "2. %s [%s]\n" +
                                "   • Overall Match: %d%%\n" +
                                "   • Yearly Salary: $%d\n" +
                                "   • Monthly Savings: $%d\n" +
                                "   • Difficulty: %s\n" +
                                "   • Remote Available: %s\n",
                        j1.getJobTitle(), j1.getCategory(), m1.overallMatch, j1.getYearlyIncomeEstimate(), j1.getEstimatedMonthlySavings(), j1.getCareerDifficulty(), j1.isRemoteAvailable() ? "Yes" : "No",
                        j2.getJobTitle(), j2.getCategory(), m2.overallMatch, j2.getYearlyIncomeEstimate(), j2.getEstimatedMonthlySavings(), j2.getCareerDifficulty(), j2.isRemoteAvailable() ? "Yes" : "No"
                );

                runOnUiThread(() -> tvComparison.setText(comparisonText));
            }
        });
    }
}
