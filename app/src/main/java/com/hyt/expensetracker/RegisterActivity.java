package com.hyt.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.hyt.expensetracker.R;

public class RegisterActivity extends AppCompatActivity {

    private EditText displayNameEditText, emailEditText, passwordEditText;
    private Spinner emojiSpinner;
    private Button registerButton;
    private TextView loginLink;
    private FirebaseManager firebaseManager;

    // Example emojis for the spinner
    private String[] emojis = {"😊", "😎", "🥳", "🚀", "💡", "💰", "📈", "🏠"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        firebaseManager = new FirebaseManager();

        displayNameEditText = findViewById(R.id.display_name_edit_text);
        emailEditText = findViewById(R.id.email_edit_text);
        passwordEditText = findViewById(R.id.password_edit_text);
        emojiSpinner = findViewById(R.id.emoji_spinner);
        registerButton = findViewById(R.id.register_button);
        loginLink = findViewById(R.id.login_link);

        // Setup emoji spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, emojis);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        emojiSpinner.setAdapter(adapter);

        registerButton.setOnClickListener(v -> registerUser());

        loginLink.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Close register activity
        });
    }

    private void registerUser() {
        String displayName = displayNameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String selectedEmoji = emojis[emojiSpinner.getSelectedItemPosition()];

        if (displayName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        registerButton.setEnabled(false); // Disable button during registration
        firebaseManager.registerUser(email, password, displayName, selectedEmoji, new FirebaseManager.OnAuthCompleteListener() {
            @Override
            public void onSuccess() {
                Toast.makeText(RegisterActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
                startActivity(intent);
                finish(); // Close register activity
            }

            @Override
            public void onFailure(String errorMessage) {
                Toast.makeText(RegisterActivity.this, "Registration failed: " + errorMessage, Toast.LENGTH_LONG).show();
                registerButton.setEnabled(true); // Re-enable button
            }
        });
    }
}
