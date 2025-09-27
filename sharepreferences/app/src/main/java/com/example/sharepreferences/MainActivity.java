package com.example.sharepreferences;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText usernameInput;
    private Button saveButton;
    private Button loadButton;
    private Button clearButton;
    private TextView welcomeText;

    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "MyPrefs";
    private static final String USERNAME_KEY = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        usernameInput = findViewById(R.id.usernameInput);
        saveButton = findViewById(R.id.saveButton);
        loadButton = findViewById(R.id.loadButton);
        clearButton = findViewById(R.id.clearButton);
        welcomeText = findViewById(R.id.welcomeText);

        // Get SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Load saved data on app start
        loadData();

        // Save button click
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });

        // Load button click
        loadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });

        // Clear button click
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearData();
            }
        });
    }

    private void saveData() {
        String username = usernameInput.getText().toString().trim();

        if (!username.isEmpty()) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(USERNAME_KEY, username);
            editor.apply(); // or commit()

            Toast.makeText(this, "Username saved!", Toast.LENGTH_SHORT).show();
            welcomeText.setText("Welcome, " + username + "!");
        } else {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadData() {
        String savedUsername = sharedPreferences.getString(USERNAME_KEY, "");

        if (!savedUsername.isEmpty()) {
            usernameInput.setText(savedUsername);
            welcomeText.setText("Welcome back, " + savedUsername + "!");
        } else {
            welcomeText.setText("No saved username");
        }
    }

    private void clearData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(USERNAME_KEY);
        editor.apply();

        usernameInput.setText("");
        welcomeText.setText("Username cleared");
        Toast.makeText(this, "Data cleared!", Toast.LENGTH_SHORT).show();
    }
}
