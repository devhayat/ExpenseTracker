package com.hyt.expensetracker; // Confirmed package name

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log; // Import Log
import android.widget.Toast; // Import Toast
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.FirebaseApp; // Import FirebaseApp
import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DISPLAY_LENGTH = 2000; // 2 seconds
    private static final String TAG = "SplashActivity"; // Tag for logging

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(R.style.Theme_ExpenseTracker_Splash); // Apply splash theme
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            try {
                // Double-check if Firebase is initialized before proceeding
                if (FirebaseApp.getApps(this).isEmpty()) {
                    Log.e(TAG, "FirebaseApp was NOT initialized by Application class!");
                    Toast.makeText(this, "App setup error: Firebase not ready.", Toast.LENGTH_LONG).show();
                    finish(); // Exit app if Firebase isn't ready
                    return;
                }

                FirebaseAuth auth = FirebaseAuth.getInstance();
                Intent mainIntent;
                if (auth.getCurrentUser() != null) {
                    // User is logged in, go to Home
                    mainIntent = new Intent(SplashActivity.this, HomeActivity.class);
                } else {
                    // No user logged in, go to Login
                    mainIntent = new Intent(SplashActivity.this, RegisterActivity.class);
                }
                startActivity(mainIntent);
                finish(); // Close splash activity
            } catch (Exception e) {
                Log.e(TAG, "Error in SplashActivity during Firebase check or intent start", e);
                Toast.makeText(this, "An unexpected error occurred: " + e.getMessage(), Toast.LENGTH_LONG).show();
                finish(); // Exit app on unexpected error
            }
        }, SPLASH_DISPLAY_LENGTH);
    }
}
