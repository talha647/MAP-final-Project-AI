package com.example.myapplication.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void addFavorite(FavoriteJobEntity favorite);

    @Query("DELETE FROM favorite_jobs WHERE email = :email AND jobId = :jobId")
    void removeFavorite(String email, String jobId);

    @Query("SELECT * FROM favorite_jobs WHERE email = :email")
    List<FavoriteJobEntity> getFavoritesForUser(String email);

    @Query("SELECT * FROM favorite_jobs WHERE email = :email AND jobId = :jobId LIMIT 1")
    FavoriteJobEntity getFavorite(String email, String jobId);
}
