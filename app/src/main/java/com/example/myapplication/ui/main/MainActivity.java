package com.example.myapplication.ui.main;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.assessment.CareerAssessmentActivity;
import com.example.myapplication.ui.assistant.LocalAiAssistantActivity;
import com.example.myapplication.ui.comparison.JobComparisonActivity;
import com.example.myapplication.ui.favorites.FavoritesActivity;
import com.example.myapplication.ui.profile.ProfileActivity;
import com.example.myapplication.viewmodel.MainViewModel;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    private MainViewModel viewModel;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        CareerRepository repository = new CareerRepository(this);
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);

        TextView tvHeaderName = findViewById(R.id.tvHeaderName);
        ImageView ivHeaderProfile = findViewById(R.id.ivHeaderProfile);
        CardView cardAiAssistantBanner = findViewById(R.id.cardAiAssistantBanner);
        MaterialButton btnStartAiConversation = findViewById(R.id.btnStartAiConversation);

        MaterialButton btnFavorites = findViewById(R.id.btnNavFavorites);
        MaterialButton btnComparison = findViewById(R.id.btnNavComparison);
        MaterialButton btnProfile = findViewById(R.id.btnNavProfile);
        MaterialButton btnAssessment = findViewById(R.id.btnNavAssessment);

        View.OnClickListener openAssistant = v -> {
            Intent intent = new Intent(MainActivity.this, LocalAiAssistantActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        };

        cardAiAssistantBanner.setOnClickListener(openAssistant);
        btnStartAiConversation.setOnClickListener(openAssistant);

        btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        });

        btnComparison.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, JobComparisonActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        });

        btnAssessment.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CareerAssessmentActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        });

        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        });

        ivHeaderProfile.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        });

        viewModel.getUserProfileLiveData().observe(this, profile -> {
            if (profile != null) {
                if (profile.getName() != null && !profile.getName().isEmpty()) {
                    tvHeaderName.setText(profile.getName());
                }
                if (profile.getProfileImagePath() != null && !profile.getProfileImagePath().isEmpty()) {
                    try {
                        ivHeaderProfile.setImageURI(Uri.parse(profile.getProfileImagePath()));
                    } catch (Exception ignored) {}
                }
            }
        });

        viewModel.loadUserData(userEmail);
    }
}
