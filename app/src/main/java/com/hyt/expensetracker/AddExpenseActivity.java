package com.hyt.expensetracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.hyt.expensetracker.R;

import java.util.HashMap;
import java.util.Map;

public class AddExpenseActivity extends AppCompatActivity {

    private EditText titleEditText, amountEditText;
    private Spinner categorySpinner;
    private Button addExpenseButton;
    private FirebaseManager firebaseManager;

    // Map categories to emojis
    private Map<String, String> categoryEmojis = new HashMap<>();
    private String[] categories = {"Food", "Transport", "Shopping", "Utilities", "Entertainment", "Health", "Education", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        firebaseManager = new FirebaseManager();

        titleEditText = findViewById(R.id.expense_title_edit_text);
        amountEditText = findViewById(R.id.expense_amount_edit_text);
        categorySpinner = findViewById(R.id.category_spinner);
        addExpenseButton = findViewById(R.id.add_expense_button);

        // Populate categoryEmojis map
        categoryEmojis.put("Food", "🍔");
        categoryEmojis.put("Transport", "🚗");
        categoryEmojis.put("Shopping", "🛍️");
        categoryEmojis.put("Utilities", "💡");
        categoryEmojis.put("Entertainment", "🎬");
        categoryEmojis.put("Health", "🏥");
        categoryEmojis.put("Education", "📚");
        categoryEmojis.put("Other", "❓");

        // Setup category spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        addExpenseButton.setOnClickListener(v -> addExpense());
    }

    private void addExpense() {
        String title = titleEditText.getText().toString().trim();
        String amountStr = amountEditText.getText().toString().trim();
        String category = categories[categorySpinner.getSelectedItemPosition()];
        String categoryEmoji = categoryEmojis.get(category);

        if (title.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid amount", Toast.LENGTH_SHORT).show();
            return;
        }

        Expense expense = new Expense(title, category, categoryEmoji, amount);

        addExpenseButton.setEnabled(false); // Disable button
        firebaseManager.addExpense(expense, new FirebaseManager.OnCompleteListener() {
            @Override
            public void onSuccess() {
                Toast.makeText(AddExpenseActivity.this, "Expense added successfully!", Toast.LENGTH_SHORT).show();
                // Trigger confetti animation here (e.g., using Lottie)
                // LottieAnimationView confettiView = findViewById(R.id.confetti_animation_view);
                // confettiView.playAnimation();
                finish(); // Go back to HomeActivity
            }

            @Override
            public void onFailure(String errorMessage) {
                Toast.makeText(AddExpenseActivity.this, "Failed to add expense: " + errorMessage, Toast.LENGTH_LONG).show();
                addExpenseButton.setEnabled(true); // Re-enable button
            }
        });
    }
}
