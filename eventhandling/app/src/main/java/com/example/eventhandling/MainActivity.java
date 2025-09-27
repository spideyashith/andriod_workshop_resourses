package com.example.introduction;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView counterText;
    private Button clickButton;
    private Button resetButton;
    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML to Java with findViewById
        counterText = findViewById(R.id.counterText);
        clickButton = findViewById(R.id.clickButton);
        resetButton = findViewById(R.id.resetButton);

        // Add click listener for click button
        clickButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter++;
                counterText.setText("Count: " + counter);
                Toast.makeText(MainActivity.this, "Clicked!", Toast.LENGTH_SHORT).show();
            }
        });

        // Add click listener for reset button
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                counter = 0;
                counterText.setText("Count: " + counter);
                Toast.makeText(MainActivity.this, "Reset!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
