package com.example.myapplication.ui.jobs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.ui.assistant.LocalAiAssistantActivity;
import com.example.myapplication.ui.favorites.FavoritesActivity;
import com.google.android.material.button.MaterialButton;

public class CareerConfirmedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_confirmed);

        String tempEmail = getIntent().getStringExtra("user_email");
        final String userEmail = tempEmail != null ? tempEmail : "default@user.com";
        String jobTitle = getIntent().getStringExtra("favorited_job_title");
        if (jobTitle == null) jobTitle = "Your Career";

        TextView tvTitle = findViewById(R.id.tvConfirmedJobTitle);
        tvTitle.setText("You have chosen " + jobTitle);

        MaterialButton btnRestartChat = findViewById(R.id.btnRestartChat);
        MaterialButton btnViewFavorites = findViewById(R.id.btnViewFavorites);

        btnRestartChat.setOnClickListener(v -> {
            Intent intent = new Intent(CareerConfirmedActivity.this, LocalAiAssistantActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
            finish();
        });

        btnViewFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(CareerConfirmedActivity.this, FavoritesActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
            finish();
        });
    }
}
