package com.example.myapplication.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainViewModel extends AndroidViewModel {
    private final CareerRepository repository;
    private final ExecutorService executorService;

    private final MutableLiveData<List<Job>> allJobsLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<Job>> recommendedJobsLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<Job>> favoriteJobsLiveData = new MutableLiveData<>();
    private final MutableLiveData<UserProfileEntity> userProfileLiveData = new MutableLiveData<>();

    public MainViewModel(@NonNull Application application) {
        super(application);
        repository = new CareerRepository(application);
        executorService = Executors.newSingleThreadExecutor();
        loadAllData();
    }

    public void loadAllData() {
        executorService.execute(() -> {
            List<Job> jobs = repository.getAllJobs();
            allJobsLiveData.postValue(jobs);
        });
    }

    public void loadUserData(String email) {
        executorService.execute(() -> {
            UserProfileEntity profile = repository.getProfile(email);
            CareerAssessmentEntity assessment = repository.getAssessment(email);
            userProfileLiveData.postValue(profile);

            List<Job> jobs = repository.getAllJobs();
            // Sort or rank jobs based on match score
            List<JobWithScore> scoredJobs = new ArrayList<>();
            for (Job job : jobs) {
                CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, job);
                scoredJobs.add(new JobWithScore(job, res.overallMatch));
            }
            scoredJobs.sort((a, b) -> Integer.compare(b.score, a.score));

            List<Job> recommended = new ArrayList<>();
            for (int i = 0; i < Math.min(20, scoredJobs.size()); i++) {
                recommended.add(scoredJobs.get(i).job);
            }
            recommendedJobsLiveData.postValue(recommended);

            List<Job> favs = repository.getFavoriteJobsForUser(email);
            favoriteJobsLiveData.postValue(favs);
        });
    }

    public LiveData<List<Job>> getAllJobsLiveData() { return allJobsLiveData; }
    public LiveData<List<Job>> getRecommendedJobsLiveData() { return recommendedJobsLiveData; }
    public LiveData<List<Job>> getFavoriteJobsLiveData() { return favoriteJobsLiveData; }
    public LiveData<UserProfileEntity> getUserProfileLiveData() { return userProfileLiveData; }

    private static class JobWithScore {
        Job job;
        int score;
        JobWithScore(Job job, int score) {
            this.job = job;
            this.score = score;
        }
    }
}
