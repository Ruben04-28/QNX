package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiptActivity extends AppCompatActivity {

    private Button orderAgainBtn;
    private ImageView backBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout); // make sure this matches your XML filename

        // Initialize views
        orderAgainBtn = findViewById(R.id.orderAgainBtn);
        backBtn = findViewById(R.id.backBtn); // fixed: direct reference to ImageView

        // Order Again button handler
        orderAgainBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ReceiptActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // close receipt screen
        });

        // Back button handler
        backBtn.setOnClickListener(v -> onBackPressed());
    }
}
