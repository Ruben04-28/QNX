package com.example.qxngrocery;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ErrorActivity extends AppCompatActivity {

    private LinearLayout orderFailedDialog;
    private Button tryAgainBtn, backToHomeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Make sure this matches your XML file name (res/layout/activity_error.xml for example)
        setContentView(R.layout.activity_error);

        // Find views
        orderFailedDialog = findViewById(R.id.orderFailedDialog);
        tryAgainBtn = findViewById(R.id.tryAgainBtn);
        backToHomeBtn = findViewById(R.id.backToHomeBtn);

        // Handle "Please Try Again" button
        tryAgainBtn.setOnClickListener(v -> {
            // Example: hide the dialog when retrying
            orderFailedDialog.setVisibility(View.GONE);
        });

        // Handle "Back to home" button
        backToHomeBtn.setOnClickListener(v -> {
            // Example: also hide the dialog (or navigate to another activity)
            orderFailedDialog.setVisibility(View.GONE);
        });
    }
}
