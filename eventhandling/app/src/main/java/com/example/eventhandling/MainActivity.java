package com.example.eventhandling;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // STEP 1: Declare UI components as private variables
    // This allows us to access them throughout the class
    private TextView displayText;
    private Button changeTextButton;
    private Button showToastButton;

    // Variable to track state
    private boolean isTextChanged = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // STEP 2: Connect Java to XML layout file
        // This tells Android which layout to display
        setContentView(R.layout.activity_main);

        // STEP 3: Connect XML views to Java variables using findViewById
        // findViewById() finds the view by its ID from XML
        displayText = findViewById(R.id.displayText);
        changeTextButton = findViewById(R.id.changeTextButton);
        showToastButton = findViewById(R.id.showToastButton);

        // STEP 4: Set up event listeners for button clicks
        // Method 1: Using anonymous OnClickListener (most common way)
        changeTextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This code runs when button is clicked
                handleTextChange();
            }
        });

        // Method 2: Using lambda expression (shorter way - same result)
        showToastButton.setOnClickListener(v -> showToastMessage());
    }

    // STEP 5: Create separate methods to handle different events
    // This keeps code organized and reusable
    private void handleTextChange() {
        if (!isTextChanged) {
            // Change text and button
            displayText.setText("Hello Android Developer! 🚀");
            changeTextButton.setText("Reset Text");
            isTextChanged = true;
        } else {
            // Reset to original
            displayText.setText("Welcome to Event Handling!");
            changeTextButton.setText("Change Text");
            isTextChanged = false;
        }
    }

    private void showToastMessage() {
        // Toast shows temporary message to user
        // FORMAT: Toast.makeText(context, message, duration)
        Toast.makeText(this, "Button clicked! 👍", Toast.LENGTH_SHORT).show();
    }
}
