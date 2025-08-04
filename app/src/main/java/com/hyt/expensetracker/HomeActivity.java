package com.hyt.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hyt.expensetracker.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HomeActivity extends AppCompatActivity {

    private TextView welcomeText, profileEmoji, streakBadge;
    private RecyclerView expensesRecyclerView;
    private FloatingActionButton addExpenseFab;
    private BottomNavigationView bottomNavigationView;

    private FirebaseManager firebaseManager;
    private ExpenseAdapter expenseAdapter;
    private List<Expense> expenseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        firebaseManager = new FirebaseManager();

        // Check if user is logged in, otherwise redirect to Login
        if (firebaseManager.getCurrentUser() == null) {
            startActivity(new Intent(HomeActivity.this, LoginActivity.class));
            finish();
            return;
        }

        welcomeText = findViewById(R.id.welcome_text);
        profileEmoji = findViewById(R.id.profile_emoji);
        streakBadge = findViewById(R.id.streak_badge);
        expensesRecyclerView = findViewById(R.id.expenses_recycler_view);
        addExpenseFab = findViewById(R.id.add_expense_fab);
        bottomNavigationView = findViewById(R.id.bottom_navigation);

        expenseList = new ArrayList<>();
        expenseAdapter = new ExpenseAdapter(expenseList);
        expensesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        expensesRecyclerView.setAdapter(expenseAdapter);

        loadUserProfile();
        loadRecentExpenses();

        addExpenseFab.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AddExpenseActivity.class);
            startActivity(intent);
        });

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    // Already on Home
                    return true;
                } else if (itemId == R.id.navigation_analytics) {
                    Toast.makeText(HomeActivity.this, "Analytics (Future Feature)", Toast.LENGTH_SHORT).show();
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    Toast.makeText(HomeActivity.this, "Profile (Future Feature)", Toast.LENGTH_SHORT).show();
                    return true;
                }
                return false;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload expenses when returning from AddExpenseActivity
        loadRecentExpenses();
    }

    private void loadUserProfile() {
        String userId = firebaseManager.getCurrentUser().getUid();
        firebaseManager.getFirestore().collection("users").document(userId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        User user = documentSnapshot.toObject(User.class);
                        if (user != null) {
                            welcomeText.setText(String.format(Locale.getDefault(), getString(R.string.welcome_back), user.getDisplayName()));
                            profileEmoji.setText(user.getEmoji());
                            streakBadge.setText(String.format(Locale.getDefault(), getString(R.string.budget_streak), user.getBudgetStreak()));
                            // Animation for welcome card/streak badge could go here
                            // e.g., welcomeCard.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));
                        }
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(HomeActivity.this, "Failed to load user profile: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void loadRecentExpenses() {
        String userId = firebaseManager.getCurrentUser().getUid();
        firebaseManager.getFirestore().collection("users")
                .document(userId)
                .collection("expenses")
                .orderBy("timestamp", Query.Direction.DESCENDING) // Order by most recent
                .limit(10) // Load last 10 expenses
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Toast.makeText(HomeActivity.this, "Error loading expenses: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (value != null) {
                        expenseList.clear();
                        for (DocumentSnapshot doc : value.getDocuments()) {
                            Expense expense = doc.toObject(Expense.class);
                            if (expense != null) {
                                expense.setId(doc.getId()); // Set the document ID
                                expenseList.add(expense);
                            }
                        }
                        expenseAdapter.notifyDataSetChanged();
                        // Animation for list items could go here
                        // e.g., expensesRecyclerView.scheduleLayoutAnimation();
                    }
                });
    }
}
