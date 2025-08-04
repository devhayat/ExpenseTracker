package com.hyt.expensetracker;

import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Objects;

public class FirebaseManager {

    private static final String TAG = "FirebaseManager";
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    public FirebaseManager() {
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
    }

    public FirebaseAuth getAuth() {
        return mAuth;
    }

    public FirebaseFirestore getFirestore() {
        return db;
    }

    public FirebaseUser getCurrentUser() {
        return mAuth.getCurrentUser();
    }

    public void registerUser(String email, String password, String displayName, String emoji, OnAuthCompleteListener listener) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser firebaseUser = mAuth.getCurrentUser();
                        if (firebaseUser != null) {
                            User user = new User(firebaseUser.getUid(), displayName, email, emoji, 0); // Initial streak 0
                            db.collection("users").document(firebaseUser.getUid())
                                    .set(user)
                                    .addOnSuccessListener(aVoid -> {
                                        Log.d(TAG, "User profile created in Firestore.");
                                        listener.onSuccess();
                                    })
                                    .addOnFailureListener(e -> {
                                        Log.w(TAG, "Error adding user document", e);
                                        listener.onFailure(e.getMessage());
                                    });
                        }
                    } else {
                        Log.w(TAG, "createUserWithEmail:failure", task.getException());
                        listener.onFailure(Objects.requireNonNull(task.getException()).getMessage());
                    }
                });
    }

    public void loginUser(String email, String password, OnAuthCompleteListener listener) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Log.d(TAG, "signInWithEmail:success");
                        listener.onSuccess();
                    } else {
                        Log.w(TAG, "signInWithEmail:failure", task.getException());
                        listener.onFailure(Objects.requireNonNull(task.getException()).getMessage());
                    }
                });
    }

    public void addExpense(Expense expense, OnCompleteListener listener) {
        if (getCurrentUser() == null) {
            listener.onFailure("User not logged in.");
            return;
        }
        db.collection("users")
                .document(getCurrentUser().getUid())
                .collection("expenses")
                .add(expense)
                .addOnSuccessListener(documentReference -> {
                    Log.d(TAG, "Expense added with ID: " + documentReference.getId());
                    listener.onSuccess();
                })
                .addOnFailureListener(e -> {
                    Log.w(TAG, "Error adding expense", e);
                    listener.onFailure(e.getMessage());
                });
    }

    // Interfaces for callbacks
    public interface OnAuthCompleteListener {
        void onSuccess();
        void onFailure(String errorMessage);
    }

    public interface OnCompleteListener {
        void onSuccess();
        void onFailure(String errorMessage);
    }
}
