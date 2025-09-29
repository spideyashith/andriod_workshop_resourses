package com.example.introduction;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);

        showLifecycleMessage("onCreate() - Activity Created");
    }

    @Override
    protected void onStart() {
        super.onStart();
        showLifecycleMessage("onStart() - Activity Visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showLifecycleMessage("onResume() - Activity Interactive");
    }

    @Override
    protected void onPause() {
        super.onPause();
        showLifecycleMessage("onPause() - Activity Paused");
    }

    @Override
    protected void onStop() {
        super.onStop();
        showLifecycleMessage("onStop() - Activity Hidden");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        showLifecycleMessage("onRestart() - Activity Restarting");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        showLifecycleMessage("onDestroy() - Activity Destroyed");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        showLifecycleMessage("onSaveInstanceState() - Saving Data");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        showLifecycleMessage("onRestoreInstanceState() - Restoring Data");
    }

    private void showLifecycleMessage(String message) {
        // Update screen text
        if (statusText != null) {
            statusText.setText(message);
        }
        // Show toast popup
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}
