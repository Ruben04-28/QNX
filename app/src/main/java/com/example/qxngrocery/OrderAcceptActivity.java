package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderAcceptActivity extends AppCompatActivity {

    private Button trackOrderButton;
    private TextView backToHomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orderaccept); // Make sure this layout exists

        // Initialize views
        trackOrderButton = findViewById(R.id.trackOrderButton);
        backToHomeText = findViewById(R.id.backToHomeText);

        // Track Order button click
        trackOrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Temporarily restart this same activity instead of undefined TrackOrderActivity
                Intent intent = new Intent(OrderAcceptActivity.this, OrderAcceptActivity.class);
                startActivity(intent);
            }
        });

        // Back to Home text click
        backToHomeText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Same trick: avoid referencing missing HomeActivity
                Intent intent = new Intent(OrderAcceptActivity.this, OrderAcceptActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}
