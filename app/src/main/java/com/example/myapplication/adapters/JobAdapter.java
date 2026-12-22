package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.model.Job;

import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {

    public static class JobDisplayItem {
        public Job job;
        public int matchScore;

        public JobDisplayItem(Job job, int matchScore) {
            this.job = job;
            this.matchScore = matchScore;
        }
    }

    private List<JobDisplayItem> jobList;
    private final OnJobClickListener listener;
    private final OnFavoriteClickListener favoriteListener;

    public interface OnJobClickListener {
        void onJobClick(Job job);
    }

    public interface OnFavoriteClickListener {
        void onFavoriteClick(Job job);
    }

    public JobAdapter(List<JobDisplayItem> jobList, OnJobClickListener listener, OnFavoriteClickListener favoriteListener) {
        this.jobList = jobList;
        this.listener = listener;
        this.favoriteListener = favoriteListener;
    }

    public void setJobList(List<JobDisplayItem> jobList) {
        this.jobList = jobList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_job_card, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        JobDisplayItem item = jobList.get(position);
        Job job = item.job;
        int score = item.matchScore;

        holder.tvTitle.setText(job.getJobTitle());
        holder.tvCategory.setText(job.getCategory());
        holder.tvDescription.setText(job.getDescription());
        holder.tvSalary.setText("Est. $" + job.getSalaryMinimum() + " - $" + job.getSalaryMaximum() + " /yr");
        holder.tvMatch.setText(score + "% Match");
        holder.pbMatch.setProgress(score);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onJobClick(job);
        });

        holder.btnFavorite.setOnClickListener(v -> {
            if (favoriteListener != null) favoriteListener.onFavoriteClick(job);
        });
    }

    @Override
    public int getItemCount() {
        return jobList != null ? jobList.size() : 0;
    }

    static class JobViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvCategory, tvDescription, tvSalary, tvMatch;
        ImageView ivJobIcon;
        ProgressBar pbMatch;
        Button btnFavorite;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvJobTitle);
            tvCategory = itemView.findViewById(R.id.tvJobCategory);
            tvDescription = itemView.findViewById(R.id.tvJobDescription);
            tvSalary = itemView.findViewById(R.id.tvJobSalary);
            tvMatch = itemView.findViewById(R.id.tvJobMatch);
            pbMatch = itemView.findViewById(R.id.pbJobMatch);
            ivJobIcon = itemView.findViewById(R.id.ivJobIcon);
            btnFavorite = itemView.findViewById(R.id.btnFavoriteCard);
        }
    }
}
