package com.example.myapplication.ui.assessment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.main.MainActivity;

public class CareerAssessmentActivity extends AppCompatActivity {
    private CheckBox cbComputer, cbEngineering, cbMedical, cbPhysical, cbCreative, cbCommunication, cbAnalytical, cbManagement, cbRemote;
    private Button btnSubmit;
    private CareerRepository repository;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_assessment);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        repository = new CareerRepository(this);

        cbComputer = findViewById(R.id.cbComputer);
        cbEngineering = findViewById(R.id.cbEngineering);
        cbMedical = findViewById(R.id.cbMedical);
        cbPhysical = findViewById(R.id.cbPhysical);
        cbCreative = findViewById(R.id.cbCreative);
        cbCommunication = findViewById(R.id.cbCommunication);
        cbAnalytical = findViewById(R.id.cbAnalytical);
        cbManagement = findViewById(R.id.cbManagement);
        cbRemote = findViewById(R.id.cbRemote);
        btnSubmit = findViewById(R.id.btnSubmitAssessment);

        btnSubmit.setOnClickListener(v -> {
            CareerAssessmentEntity assessment = new CareerAssessmentEntity(
                    userEmail,
                    cbComputer.isChecked(),
                    cbEngineering.isChecked(),
                    cbMedical.isChecked(),
                    cbPhysical.isChecked(),
                    cbCreative.isChecked(),
                    cbCommunication.isChecked(),
                    cbAnalytical.isChecked(),
                    cbManagement.isChecked(),
                    cbRemote.isChecked(),
                    "Bachelor's Degree",
                    3,
                    90000
            );

            repository.saveAssessment(assessment, () -> {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Career Assessment Saved Successfully!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(CareerAssessmentActivity.this, MainActivity.class);
                    intent.putExtra("user_email", userEmail);
                    startActivity(intent);
                    finish();
                });
            });
        });
    }
}
