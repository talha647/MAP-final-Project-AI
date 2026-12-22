package com.example.myapplication.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "saving_goals")
public class SavingGoalEntity {
    @PrimaryKey
    @NonNull
    private String email;
    private int monthlySavingGoal;
    private int yearlySavingGoal;
    private int customMonthlyExpenses;

    public SavingGoalEntity(@NonNull String email, int monthlySavingGoal, int yearlySavingGoal, int customMonthlyExpenses) {
        this.email = email;
        this.monthlySavingGoal = monthlySavingGoal;
        this.yearlySavingGoal = yearlySavingGoal;
        this.customMonthlyExpenses = customMonthlyExpenses;
    }

    @NonNull
    public String getEmail() { return email; }
    public void setEmail(@NonNull String email) { this.email = email; }

    public int getMonthlySavingGoal() { return monthlySavingGoal; }
    public void setMonthlySavingGoal(int monthlySavingGoal) { this.monthlySavingGoal = monthlySavingGoal; }

    public int getYearlySavingGoal() { return yearlySavingGoal; }
    public void setYearlySavingGoal(int yearlySavingGoal) { this.yearlySavingGoal = yearlySavingGoal; }

    public int getCustomMonthlyExpenses() { return customMonthlyExpenses; }
    public void setCustomMonthlyExpenses(int customMonthlyExpenses) { this.customMonthlyExpenses = customMonthlyExpenses; }
}
