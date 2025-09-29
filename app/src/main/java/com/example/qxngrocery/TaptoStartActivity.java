package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class TaptoStartActivity extends AppCompatActivity {

    private Button btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_taptostart);

        btnGetStarted = findViewById(R.id.btn_get_started);

        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // ✅ Change to your next activity (example: LoginActivity)
                Intent intent = new Intent(TaptoStartActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // optional: close TaptoStartActivity
            }
        });
    }
}
