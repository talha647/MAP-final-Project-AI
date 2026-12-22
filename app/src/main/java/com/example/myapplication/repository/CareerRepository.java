package com.example.myapplication.repository;

import android.content.Context;

import com.example.myapplication.database.AppDatabase;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.FavoriteJobEntity;
import com.example.myapplication.database.SavingGoalEntity;
import com.example.myapplication.database.UserDao;
import com.example.myapplication.database.UserEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.database.FavoriteDao;
import com.example.myapplication.model.Job;
import com.example.myapplication.utils.DatasetLoader;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CareerRepository {
    private final UserDao userDao;
    private final FavoriteDao favoriteDao;
    private final Context context;
    private final ExecutorService executorService;

    public CareerRepository(Context context) {
        this.context = context.getApplicationContext();
        AppDatabase db = AppDatabase.getInstance(this.context);
        userDao = db.userDao();
        favoriteDao = db.favoriteDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public List<Job> getAllJobs() {
        return DatasetLoader.loadJobs(context);
    }

    public Job getJobById(String jobId) {
        List<Job> jobs = getAllJobs();
        for (Job job : jobs) {
            if (job.getJobId().equals(jobId)) {
                return job;
            }
        }
        return null;
    }

    public void insertUser(UserEntity user, Runnable callback) {
        executorService.execute(() -> {
            userDao.insertUser(user);
            if (callback != null) callback.run();
        });
    }

    public UserEntity getUserByEmail(String email) {
        return userDao.getUserByEmail(email);
    }

    public void saveProfile(UserProfileEntity profile, Runnable callback) {
        executorService.execute(() -> {
            userDao.insertProfile(profile);
            if (callback != null) callback.run();
        });
    }

    public UserProfileEntity getProfile(String email) {
        return userDao.getProfileByEmail(email);
    }

    public void saveAssessment(CareerAssessmentEntity assessment, Runnable callback) {
        executorService.execute(() -> {
            userDao.insertAssessment(assessment);
            if (callback != null) callback.run();
        });
    }

    public CareerAssessmentEntity getAssessment(String email) {
        return userDao.getAssessmentByEmail(email);
    }

    public void saveSavingGoal(SavingGoalEntity goal, Runnable callback) {
        executorService.execute(() -> {
            userDao.insertSavingGoal(goal);
            if (callback != null) callback.run();
        });
    }

    public SavingGoalEntity getSavingGoal(String email) {
        return userDao.getSavingGoalByEmail(email);
    }

    public void addFavorite(String email, String jobId, Runnable callback) {
        executorService.execute(() -> {
            FavoriteJobEntity entity = new FavoriteJobEntity(email, jobId, System.currentTimeMillis());
            favoriteDao.addFavorite(entity);
            if (callback != null) callback.run();
        });
    }

    public void removeFavorite(String email, String jobId, Runnable callback) {
        executorService.execute(() -> {
            favoriteDao.removeFavorite(email, jobId);
            if (callback != null) callback.run();
        });
    }

    public boolean isFavorite(String email, String jobId) {
        return favoriteDao.getFavorite(email, jobId) != null;
    }

    public List<Job> getFavoriteJobsForUser(String email) {
        List<FavoriteJobEntity> favEntities = favoriteDao.getFavoritesForUser(email);
        List<Job> allJobs = getAllJobs();
        List<Job> favJobs = new ArrayList<>();
        for (FavoriteJobEntity fe : favEntities) {
            for (Job job : allJobs) {
                if (job.getJobId().equals(fe.getJobId())) {
                    favJobs.add(job);
                    break;
                }
            }
        }
        return favJobs;
    }
}
