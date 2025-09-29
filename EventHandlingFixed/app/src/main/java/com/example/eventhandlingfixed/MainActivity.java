package com.example.eventhandlingfixed;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // STEP 1: Declare UI components
    TextView textDisplay;
    Button btnClick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // STEP 2: Connect to XML layout
        setContentView(R.layout.activity_main);

        // STEP 3: Find views by ID - connecting XML to Java
        textDisplay = findViewById(R.id.textDisplay);
        btnClick = findViewById(R.id.btnClick);

        // STEP 4: Set up event handling - what happens when button is clicked
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Event handling code - runs when button is clicked
                textDisplay.setText("Button Clicked Successfully! 🎉");
                Toast.makeText(MainActivity.this, "Event Handled!",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
