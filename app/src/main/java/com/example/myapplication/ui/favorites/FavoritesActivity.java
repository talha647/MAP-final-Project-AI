package com.example.myapplication.ui.favorites;

import android.content.Intent;
import android.os.Bundle;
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
import com.example.myapplication.ui.jobs.JobDetailActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class FavoritesActivity extends AppCompatActivity {
    private CareerRepository repository;
    private JobAdapter jobAdapter;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);

        RecyclerView rvFavorites = findViewById(R.id.rvFavorites);
        rvFavorites.setLayoutManager(new LinearLayoutManager(this));

        jobAdapter = new JobAdapter(new ArrayList<>(), job -> {
            Intent intent = new Intent(FavoritesActivity.this, JobDetailActivity.class);
            intent.putExtra("job_id", job.getJobId());
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        }, job -> {
            repository.removeFavorite(userEmail, job.getJobId(), () -> {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Removed from Favorites", Toast.LENGTH_SHORT).show();
                    loadFavorites();
                });
            });
        });

        rvFavorites.setAdapter(jobAdapter);
        loadFavorites();
    }

    private void loadFavorites() {
        final String finalEmail = userEmail;
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Job> favs = repository.getFavoriteJobsForUser(finalEmail);
            UserProfileEntity profile = repository.getProfile(finalEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(finalEmail);

            List<JobAdapter.JobDisplayItem> displayItems = new ArrayList<>();
            for (Job job : favs) {
                CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, job);
                displayItems.add(new JobAdapter.JobDisplayItem(job, res.overallMatch));
            }

            displayItems.sort((a, b) -> Integer.compare(b.matchScore, a.matchScore));
            runOnUiThread(() -> jobAdapter.setJobList(displayItems));
        });
    }
}
