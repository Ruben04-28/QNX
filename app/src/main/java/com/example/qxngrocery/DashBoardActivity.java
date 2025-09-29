package com.example.qxngrocery;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashBoardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Show a welcome message
        TextView textViewDashboard = findViewById(R.id.textViewDashboard);
        textViewDashboard.setText("Welcome to the Dashboard!");
    }
}
