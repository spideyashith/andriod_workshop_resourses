package com.example.multiplescreens;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.multiplescreens.R;

public class MainActivity extends AppCompatActivity {

    private EditText nameInput;
    private Button goButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameInput = findViewById(R.id.nameInput);
        goButton = findViewById(R.id.goButton);

        goButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString();

                // Create Intent to navigate to second activity
                Intent intent = new Intent(MainActivity.this, com.example.introduction.WelcomeActivity.class);

                // Pass data to next screen
                intent.putExtra("NAME", name);

                startActivity(intent);
            }
        });
    }
}
