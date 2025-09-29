package com.example.qxngrocery;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EggActivity extends AppCompatActivity {

    // Declare views
    EditText searchBar;
    LinearLayout navShop, navExplore, navCart, navFavourite, navAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_egg); // Make sure your XML is named activity_main.xml

        // Find views
        searchBar = findViewById(R.id.search_bar);
        navShop = findViewById(R.id.nav_shop);
        navExplore = findViewById(R.id.nav_explore);
        navCart = findViewById(R.id.nav_cart);
        navFavourite = findViewById(R.id.nav_favourite);
        navAccount = findViewById(R.id.nav_account);

        // Search bar example
        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            String query = searchBar.getText().toString().trim();
            if (!query.isEmpty()) {
                Toast.makeText(EggActivity.this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
            }
            return true;
        });

        // Bottom navigation clicks
        navShop.setOnClickListener(v ->
                Toast.makeText(EggActivity.this, "Shop clicked", Toast.LENGTH_SHORT).show());

        navExplore.setOnClickListener(v ->
                Toast.makeText(EggActivity.this, "Explore clicked", Toast.LENGTH_SHORT).show());

        navCart.setOnClickListener(v ->
                Toast.makeText(EggActivity.this, "Cart clicked", Toast.LENGTH_SHORT).show());

        navFavourite.setOnClickListener(v ->
                Toast.makeText(EggActivity.this, "Favourite clicked", Toast.LENGTH_SHORT).show());

        navAccount.setOnClickListener(v ->
                Toast.makeText(EggActivity.this, "Account clicked", Toast.LENGTH_SHORT).show());
    }
}
