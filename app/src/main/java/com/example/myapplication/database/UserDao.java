package com.example.myapplication.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

@Dao
public interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertUser(UserEntity user);

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity getUserByEmail(String email);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertProfile(UserProfileEntity profile);

    @Query("SELECT * FROM user_profiles WHERE email = :email LIMIT 1")
    UserProfileEntity getProfileByEmail(String email);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAssessment(CareerAssessmentEntity assessment);

    @Query("SELECT * FROM career_assessments WHERE email = :email LIMIT 1")
    CareerAssessmentEntity getAssessmentByEmail(String email);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertSavingGoal(SavingGoalEntity goal);

    @Query("SELECT * FROM saving_goals WHERE email = :email LIMIT 1")
    SavingGoalEntity getSavingGoalByEmail(String email);
}
