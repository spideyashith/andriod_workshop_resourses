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

    // UI elements
    private EditText usernameInput;
    private Button saveButton;
    private Button loadButton;
    private Button clearButton;
    private TextView welcomeText;

    // SharedPreferences object
    private SharedPreferences sharedPreferences;

    // Keys and file name
    private static final String PREFS_NAME = "MyPrefs";   // file name
    private static final String USERNAME_KEY = "username"; // key for saving data

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views from XML
        usernameInput = findViewById(R.id.usernameInput);
        saveButton = findViewById(R.id.saveButton);
        loadButton = findViewById(R.id.loadButton);
        clearButton = findViewById(R.id.clearButton);
        welcomeText = findViewById(R.id.welcomeText);

        // Get SharedPreferences file (MyPrefs.xml)
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Load saved username (if exists) when app starts
        loadData();

        // Save button → save username to SharedPreferences
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });

        // Load button → load username from SharedPreferences
        loadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadData();
            }
        });

        // Clear button → delete username from SharedPreferences
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearData();
            }
        });
    }

    // 🔹 Save username into SharedPreferences
    private void saveData() {
        String username = usernameInput.getText().toString().trim();

        if (!username.isEmpty()) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(USERNAME_KEY, username); // store value
            editor.apply(); // save changes

            Toast.makeText(this, "Username saved!", Toast.LENGTH_SHORT).show();
            welcomeText.setText("Welcome, " + username + "!");
        } else {
            Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
        }
    }

    // 🔹 Load username from SharedPreferences
    private void loadData() {
        String savedUsername = sharedPreferences.getString(USERNAME_KEY, ""); // default = ""

        if (!savedUsername.isEmpty()) {
            usernameInput.setText(savedUsername); // show in input field
            welcomeText.setText("Welcome back, " + savedUsername + "!");
        } else {
            welcomeText.setText("No saved username");
        }
    }

    // 🔹 Clear username from SharedPreferences
    private void clearData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove(USERNAME_KEY); // remove specific key
        editor.apply();

        usernameInput.setText(""); // clear input field
        welcomeText.setText("Username cleared");
        Toast.makeText(this, "Data cleared!", Toast.LENGTH_SHORT).show();
    }
}
