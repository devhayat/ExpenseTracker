package com.hyt.expensetracker;

public class User {
    private String uid;
    private String displayName;
    private String email;
    private String emoji;
    private int budgetStreak;

    public User() {
        // Required for Firebase Firestore
    }

    public User(String uid, String displayName, String email, String emoji, int budgetStreak) {
        this.uid = uid;
        this.displayName = displayName;
        this.email = email;
        this.emoji = emoji;
        this.budgetStreak = budgetStreak;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmoji() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    public int getBudgetStreak() {
        return budgetStreak;
    }

    public void setBudgetStreak(int budgetStreak) {
        this.budgetStreak = budgetStreak;
    }
}
