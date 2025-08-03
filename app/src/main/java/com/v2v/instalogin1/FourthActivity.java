package com.v2v.instalogin1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FourthActivity extends AppCompatActivity {

    TextView welcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fourth);

        welcomeText = findViewById(R.id.welcomeText); // Example ID

        // Get the username from Intent
        String username = getIntent().getStringExtra("username");

        // Check and display
        if (username != null && !username.isEmpty()) {
            welcomeText.setText("Welcome " + username);
        } else {
            welcomeText.setText("Welcome Guest");
        }
    }
}