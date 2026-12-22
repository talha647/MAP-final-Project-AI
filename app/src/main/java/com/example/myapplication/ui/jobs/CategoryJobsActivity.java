package com.example.myapplication.ui.jobs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.JobAdapter;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class CategoryJobsActivity extends AppCompatActivity {
    private CareerRepository repository;
    private JobAdapter jobAdapter;
    private String categoryName;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_jobs);

        categoryName = getIntent().getStringExtra("category_name");
        userEmail = getIntent().getStringExtra("user_email");
        if (categoryName == null) categoryName = "Computer & IT";
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);

        TextView tvTitle = findViewById(R.id.tvCategoryTitle);
        tvTitle.setText(categoryName);

        RecyclerView rvJobs = findViewById(R.id.rvCategoryJobs);
        rvJobs.setLayoutManager(new LinearLayoutManager(this));

        jobAdapter = new JobAdapter(new ArrayList<>(), job -> {
            Intent intent = new Intent(CategoryJobsActivity.this, JobDetailActivity.class);
            intent.putExtra("job_id", job.getJobId());
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        }, job -> {
            repository.addFavorite(userEmail, job.getJobId(), () -> {
                runOnUiThread(() -> Toast.makeText(this, "Added to Favorites!", Toast.LENGTH_SHORT).show());
            });
        });

        rvJobs.setAdapter(jobAdapter);

        final String finalEmail = userEmail;
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Job> allJobs = repository.getAllJobs();
            UserProfileEntity profile = repository.getProfile(finalEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(finalEmail);

            List<JobAdapter.JobDisplayItem> displayItems = new ArrayList<>();
            for (Job job : allJobs) {
                if (job.getCategory().equalsIgnoreCase(categoryName)) {
                    CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, job);
                    displayItems.add(new JobAdapter.JobDisplayItem(job, res.overallMatch));
                }
            }

            // Sort in descending order of match percentage (Highest Match -> Lowest Match)
            displayItems.sort((a, b) -> Integer.compare(b.matchScore, a.matchScore));

            runOnUiThread(() -> jobAdapter.setJobList(displayItems));
        });
    }
}
