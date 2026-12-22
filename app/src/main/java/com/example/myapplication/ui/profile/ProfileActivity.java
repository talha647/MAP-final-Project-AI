package com.example.myapplication.ui.profile;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.assessment.CareerAssessmentActivity;

public class ProfileActivity extends AppCompatActivity {
    private ImageView ivProfilePic;
    private EditText etName, etAge, etEducation, etSkills, etCategory;
    private Button btnSelectPhoto, btnSaveProfile;
    private CareerRepository repository;
    private String userEmail;
    private String imageUriString = "";

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        imageUriString = uri.toString();
                        ivProfilePic.setImageURI(uri);
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);

        ivProfilePic = findViewById(R.id.ivProfilePic);
        etName = findViewById(R.id.etProfileName);
        etAge = findViewById(R.id.etProfileAge);
        etEducation = findViewById(R.id.etProfileEducation);
        etSkills = findViewById(R.id.etProfileSkills);
        etCategory = findViewById(R.id.etProfileCategory);
        btnSelectPhoto = findViewById(R.id.btnSelectPhoto);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        btnSelectPhoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
        });

        btnSaveProfile.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String ageStr = etAge.getText().toString().trim();
            String education = etEducation.getText().toString().trim();
            String skills = etSkills.getText().toString().trim();
            String category = etCategory.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            int age = 25;
            try {
                age = Integer.parseInt(ageStr);
            } catch (Exception ignored) {}

            UserProfileEntity profile = new UserProfileEntity(
                    userEmail, name, age, "Not Specified", education, "Bachelor",
                    skills, "Mid-Level", "General", category, 90000, "Global",
                    imageUriString, "Career Growth"
            );

            repository.saveProfile(profile, () -> {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(ProfileActivity.this, CareerAssessmentActivity.class);
                    intent.putExtra("user_email", userEmail);
                    startActivity(intent);
                    finish();
                });
            });
        });
    }
}
