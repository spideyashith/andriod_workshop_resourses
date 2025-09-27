package com.example.introduction;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView nameText;
    private Button colorButton;
    private View mainLayout;
    private boolean isBlue = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameText = findViewById(R.id.nameText);
        colorButton = findViewById(R.id.colorButton);
        mainLayout = findViewById(R.id.main);

        colorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isBlue) {
                    mainLayout.setBackgroundColor(0xFFFFE0B2); // Light Orange
                    isBlue = false;
                } else {
                    mainLayout.setBackgroundColor(0xFFE3F2FD); // Light Blue
                    isBlue = true;
                }
            }
        });
    }
}
