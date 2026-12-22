package com.example.myapplication.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_jobs")
public class FavoriteJobEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String email;
    private String jobId;
    private long addedTimestamp;

    public FavoriteJobEntity(String email, String jobId, long addedTimestamp) {
        this.email = email;
        this.jobId = jobId;
        this.addedTimestamp = addedTimestamp;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public long getAddedTimestamp() { return addedTimestamp; }
    public void setAddedTimestamp(long addedTimestamp) { this.addedTimestamp = addedTimestamp; }
}
