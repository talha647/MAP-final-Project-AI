package com.example.myapplication.ui.assistant;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.CategoryAdapter;
import com.example.myapplication.adapters.ChatAdapter;
import com.example.myapplication.database.CareerAssessmentEntity;
import com.example.myapplication.database.UserProfileEntity;
import com.example.myapplication.ml.CareerMatchingEngine;
import com.example.myapplication.model.ChatMessage;
import com.example.myapplication.model.Job;
import com.example.myapplication.repository.CareerRepository;
import com.example.myapplication.ui.jobs.JobDetailActivity;
import com.example.myapplication.viewmodel.AssistantViewModel;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;

public class LocalAiAssistantActivity extends AppCompatActivity {
    private AssistantViewModel viewModel;
    private CareerRepository repository;
    private EditText etQuery;
    private RecyclerView rvChat;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> chatMessageList;
    private LinearLayout layoutCategoryContainer, layoutQuestionOptionsContainer, layoutJobButtonsContainer;
    private String userEmail;
    private String selectedCategory = null;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private List<Job> currentTopJobs = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_local_ai_assistant);

        userEmail = getIntent().getStringExtra("user_email");
        if (userEmail == null) userEmail = "default@user.com";

        viewModel = new AssistantViewModel(getApplication());
        repository = new CareerRepository(this);

        etQuery = findViewById(R.id.etAssistantQuery);
        Button btnSend = findViewById(R.id.btnSendQuery);
        rvChat = findViewById(R.id.rvChat);
        layoutCategoryContainer = findViewById(R.id.layoutCategoryContainer);
        layoutQuestionOptionsContainer = findViewById(R.id.layoutQuestionOptionsContainer);
        layoutJobButtonsContainer = findViewById(R.id.layoutJobButtonsContainer);

        chatMessageList = new ArrayList<>();
        chatAdapter = new ChatAdapter(chatMessageList);
        rvChat.setLayoutManager(new LinearLayoutManager(this));
        rvChat.setAdapter(chatAdapter);

        RecyclerView rvCategories = findViewById(R.id.rvCategories);
        rvCategories.setLayoutManager(new LinearLayoutManager(this));

        List<String> categories = Arrays.asList(
                "Computer & IT",
                "Engineering",
                "Medical & Healthcare",
                "Business & Finance",
                "Education",
                "Government & Public Sector",
                "Physical & Field Jobs",
                "Creative & Design",
                "Science & Research",
                "Skilled Trades",
                "Media & Communication",
                "Management"
        );

        CategoryAdapter categoryAdapter = new CategoryAdapter(categories, categoryName -> {
            selectedCategory = categoryName;
            addUserMessage("I am interested in " + categoryName);
            layoutCategoryContainer.setVisibility(View.GONE);
            layoutJobButtonsContainer.setVisibility(View.GONE);

            handler.postDelayed(() -> {
                addAiMessage("Great choice! You selected " + categoryName + ".\n\nWhat is in your mind?");
                layoutQuestionOptionsContainer.setVisibility(View.VISIBLE);
            }, 2000);
        });

        rvCategories.setAdapter(categoryAdapter);

        String favoritedJob = getIntent().getStringExtra("favorited_job_title");
        if (favoritedJob != null && !favoritedJob.isEmpty()) {
            handler.postDelayed(() -> {
                addUserMessage("I have chosen " + favoritedJob + " as my career!");
                handler.postDelayed(() -> {
                    addAiMessage("🎉 Congratulations! You have successfully chosen your career: " + favoritedJob + "! This is a fantastic milestone in your professional journey. Feel free to ask me anything else about preparing for this role.");
                }, 2000);
            }, 1000);
        } else {
            // Initial WhatsApp-style greeting flow
            addAiMessage("Hi! Let's find the right career for you.");
            handler.postDelayed(() -> {
                addAiMessage("What type of job are you interested in?");
                layoutCategoryContainer.setVisibility(View.VISIBLE);
            }, 2000);
        }

        MaterialButton btnOptMatchSkills = findViewById(R.id.btnOptMatchSkills);
        MaterialButton btnOptBestCareer = findViewById(R.id.btnOptBestCareer);
        MaterialButton btnOptSkillsLearn = findViewById(R.id.btnOptSkillsLearn);
        MaterialButton btnOptSavings = findViewById(R.id.btnOptSavings);

        btnOptMatchSkills.setOnClickListener(v -> handleJobMatchOption("Which jobs match my skills?"));
        btnOptBestCareer.setOnClickListener(v -> handleJobMatchOption("Which career is best for me?"));
        btnOptSkillsLearn.setOnClickListener(v -> handleTextOption("What skills should I learn?"));
        btnOptSavings.setOnClickListener(v -> handleTextOption("Which job has better savings?"));

        MaterialButton btnJob1 = findViewById(R.id.btnJob1);
        MaterialButton btnJob2 = findViewById(R.id.btnJob2);
        MaterialButton btnJob3 = findViewById(R.id.btnJob3);
        MaterialButton btnJob4 = findViewById(R.id.btnJob4);

        btnJob1.setOnClickListener(v -> openJobDetail(0));
        btnJob2.setOnClickListener(v -> openJobDetail(1));
        btnJob3.setOnClickListener(v -> openJobDetail(2));
        btnJob4.setOnClickListener(v -> openJobDetail(3));

        btnSend.setOnClickListener(v -> {
            String query = etQuery.getText().toString().trim();
            if (!query.isEmpty()) {
                handleUserQuery(query);
                etQuery.setText("");
            }
        });
    }

    private void addUserMessage(String message) {
        chatMessageList.add(new ChatMessage(message, true));
        chatAdapter.notifyItemInserted(chatMessageList.size() - 1);
        rvChat.scrollToPosition(chatMessageList.size() - 1);
    }

    private void addAiMessage(String message) {
        chatMessageList.add(new ChatMessage(message, false));
        chatAdapter.notifyItemInserted(chatMessageList.size() - 1);
        rvChat.scrollToPosition(chatMessageList.size() - 1);
    }

    private void handleJobMatchOption(String question) {
        addUserMessage(question);
        layoutQuestionOptionsContainer.setVisibility(View.GONE);
        layoutCategoryContainer.setVisibility(View.GONE);

        final String finalEmail = userEmail;
        final String cat = selectedCategory;

        Executors.newSingleThreadExecutor().execute(() -> {
            List<Job> allJobs = repository.getAllJobs();
            UserProfileEntity profile = repository.getProfile(finalEmail);
            CareerAssessmentEntity assessment = repository.getAssessment(finalEmail);

            List<ScoredJob> scored = new ArrayList<>();
            for (Job j : allJobs) {
                if (cat == null || cat.isEmpty() || j.getCategory().equalsIgnoreCase(cat)) {
                    CareerMatchingEngine.MatchResult res = CareerMatchingEngine.calculateMatch(profile, assessment, j);
                    scored.add(new ScoredJob(j, res.overallMatch));
                }
            }
            scored.sort((a, b) -> Integer.compare(b.score, a.score));

            currentTopJobs.clear();
            List<String> topTitles = new ArrayList<>();
            for (int i = 0; i < Math.min(4, scored.size()); i++) {
                ScoredJob sj = scored.get(i);
                currentTopJobs.add(sj.job);
                topTitles.add((i + 1) + ". " + sj.job.getJobTitle() + " (" + sj.score + "% Match)");
            }

            runOnUiThread(() -> {
                handler.postDelayed(() -> {
                    addAiMessage("Here are the best matching jobs for you. Tap any job button below to view its complete details:");

                    MaterialButton btnJob1 = findViewById(R.id.btnJob1);
                    MaterialButton btnJob2 = findViewById(R.id.btnJob2);
                    MaterialButton btnJob3 = findViewById(R.id.btnJob3);
                    MaterialButton btnJob4 = findViewById(R.id.btnJob4);

                    if (!topTitles.isEmpty()) { btnJob1.setText(topTitles.get(0)); btnJob1.setVisibility(View.VISIBLE); } else { btnJob1.setVisibility(View.GONE); }
                    if (topTitles.size() > 1) { btnJob2.setText(topTitles.get(1)); btnJob2.setVisibility(View.VISIBLE); } else { btnJob2.setVisibility(View.GONE); }
                    if (topTitles.size() > 2) { btnJob3.setText(topTitles.get(2)); btnJob3.setVisibility(View.VISIBLE); } else { btnJob3.setVisibility(View.GONE); }
                    if (topTitles.size() > 3) { btnJob4.setText(topTitles.get(3)); btnJob4.setVisibility(View.VISIBLE); } else { btnJob4.setVisibility(View.GONE); }

                    layoutJobButtonsContainer.setVisibility(View.VISIBLE);
                }, 2000);
            });
        });
    }

    private void handleTextOption(String question) {
        addUserMessage(question);
        layoutQuestionOptionsContainer.setVisibility(View.GONE);
        layoutCategoryContainer.setVisibility(View.GONE);
        layoutJobButtonsContainer.setVisibility(View.GONE);

        handler.postDelayed(() -> {
            String answer = viewModel.askAssistantForCategory(userEmail, selectedCategory, question);
            addAiMessage(answer);
        }, 2000);
    }

    private void handleUserQuery(String query) {
        addUserMessage(query);
        layoutCategoryContainer.setVisibility(View.GONE);
        layoutQuestionOptionsContainer.setVisibility(View.GONE);
        layoutJobButtonsContainer.setVisibility(View.GONE);

        handler.postDelayed(() -> {
            String answer = viewModel.askAssistantForCategory(userEmail, selectedCategory, query);
            addAiMessage(answer);
        }, 2000);
    }

    private void openJobDetail(int index) {
        if (index >= 0 && index < currentTopJobs.size()) {
            Job job = currentTopJobs.get(index);
            Intent intent = new Intent(LocalAiAssistantActivity.this, JobDetailActivity.class);
            intent.putExtra("job_id", job.getJobId());
            intent.putExtra("user_email", userEmail);
            startActivity(intent);
        }
    }

    private static class ScoredJob {
        Job job;
        int score;
        ScoredJob(Job job, int score) {
            this.job = job;
            this.score = score;
        }
    }
}
