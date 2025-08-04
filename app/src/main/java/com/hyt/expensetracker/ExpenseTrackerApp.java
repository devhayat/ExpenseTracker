package com.hyt.expensetracker; // Confirmed package name

import android.app.Application;
import android.util.Log; // Import Log class
import com.google.firebase.FirebaseApp;

public class ExpenseTrackerApp extends Application {
    private static final String TAG = "ExpenseTrackerApp"; // Define a TAG for logging

    @Override
    public void onCreate() {
        super.onCreate();
        try {
            // Initialize Firebase
            FirebaseApp.initializeApp(this);
            Log.d(TAG, "FirebaseApp initialized successfully in Application.onCreate()!");
        } catch (Exception e) {
            Log.e(TAG, "FATAL ERROR: FirebaseApp initialization failed!", e); // Log any exception
            // You might want to show a user-friendly error or exit the app here
            // System.exit(1); // For debugging, force app exit
        }
    }
}
