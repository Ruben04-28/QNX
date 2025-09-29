package com.example.qxngrocery;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BeveragesActivity extends AppCompatActivity {

    // Declare buttons
    Button btnAddDietCoke, btnAddSprite, btnAddAppleGrape, btnAddOrange, btnAddCoke, btnAddPepsi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_beverages); // make sure this XML exists

        // Find views by ID
        btnAddDietCoke = findViewById(R.id.btn_diet_coke);
        btnAddSprite = findViewById(R.id.btn_sprite);
        btnAddAppleGrape = findViewById(R.id.btn_apple_grape);
        btnAddOrange = findViewById(R.id.btn_orange);
        btnAddCoke = findViewById(R.id.btn_coke);
        btnAddPepsi = findViewById(R.id.btn_pepsi);

        // Set click listeners
        btnAddDietCoke.setOnClickListener(v -> showToast("Diet Coke added to cart"));
        btnAddSprite.setOnClickListener(v -> showToast("Sprite Can added to cart"));
        btnAddAppleGrape.setOnClickListener(v -> showToast("Apple & Grape Juice added to cart"));
        btnAddOrange.setOnClickListener(v -> showToast("Orange Juice added to cart"));
        btnAddCoke.setOnClickListener(v -> showToast("Coca Cola Can added to cart"));
        btnAddPepsi.setOnClickListener(v -> showToast("Pepsi Can added to cart"));
    }

    private void showToast(String message) {
        Toast.makeText(BeveragesActivity.this, message, Toast.LENGTH_SHORT).show();
    }
}
