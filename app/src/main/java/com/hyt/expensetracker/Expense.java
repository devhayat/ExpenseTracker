package com.hyt.expensetracker;

import com.google.firebase.firestore.ServerTimestamp;
import java.util.Date;

public class Expense {
    private String id; // Firestore document ID
    private String title;
    private String category;
    private String categoryEmoji;
    private double amount;
    @ServerTimestamp
    private Date timestamp; // Automatically set by Firestore

    public Expense() {
        // Required for Firebase Firestore
    }

    public Expense(String title, String category, String categoryEmoji, double amount) {
        this.title = title;
        this.category = category;
        this.categoryEmoji = categoryEmoji;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategoryEmoji() {
        return categoryEmoji;
    }

    public void setCategoryEmoji(String categoryEmoji) {
        this.categoryEmoji = categoryEmoji;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
