package com.example.myapplication.utils;

import android.content.Context;

import com.example.myapplication.model.Job;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class DatasetLoader {
    private static List<Job> cachedJobs = null;

    public static List<Job> loadJobs(Context context) {
        if (cachedJobs != null && !cachedJobs.isEmpty()) {
            return cachedJobs;
        }
        try {
            InputStream is = context.getAssets().open("jobs_dataset.json");
            InputStreamReader reader = new InputStreamReader(is);
            Type listType = new TypeToken<List<Job>>(){}.getType();
            Gson gson = new Gson();
            cachedJobs = gson.fromJson(reader, listType);
            reader.close();
            is.close();
        } catch (Exception e) {
            e.printStackTrace();
            cachedJobs = new ArrayList<>();
        }
        return cachedJobs;
    }
}
