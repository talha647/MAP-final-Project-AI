package com.example.myapplication.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.database.UserEntity;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.main.MainActivity;

import java.util.concurrent.Executors;

public class RegisterActivity extends AppCompatActivity {
    private EditText etName, etEmail, etPassword;
    private Button btnRegister, btnBackToLogin;
    private CareerRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        repository = new CareerRepository(this);

        etName = findViewById(R.id.etRegName);
        etEmail = findViewById(R.id.etRegEmail);
        etPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);
        btnBackToLogin = findViewById(R.id.btnBackToLogin);

        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                UserEntity existing = repository.getUserByEmail(email);
                if (existing != null) {
                    runOnUiThread(() -> Toast.makeText(this, "User already exists with this email", Toast.LENGTH_SHORT).show());
                } else {
                    UserEntity newUser = new UserEntity(email, name, password);
                    repository.insertUser(newUser, () -> {
                        runOnUiThread(() -> {
                            Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
                            intent.putExtra("user_email", email);
                            startActivity(intent);
                            finish();
                        });
                    });
                }
            });
        });

        btnBackToLogin.setOnClickListener(v -> finish());
    }
}
