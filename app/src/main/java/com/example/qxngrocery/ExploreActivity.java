package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ExploreActivity extends AppCompatActivity {

    private EditText searchBar;
    private LinearLayout navShop, navExplore, navCart, navFavourite, navAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        // Initialize views
        searchBar = findViewById(R.id.search_bar);
        navShop = findViewById(R.id.nav_shop);
        navExplore = findViewById(R.id.nav_explore);
        navCart = findViewById(R.id.nav_cart);
        navFavourite = findViewById(R.id.nav_favourite);
        navAccount = findViewById(R.id.nav_account);

        // Search bar action
        searchBar.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = searchBar.getText().toString().trim();
                if (!query.isEmpty()) {
                    Toast.makeText(this, "Searching: " + query, Toast.LENGTH_SHORT).show();
                }
                return true;
            }
            return false;
        });

        // Bottom Navigation clicks
        navShop.setOnClickListener(v -> startActivity(new Intent(this, HomeScreenActivity.class)));

        navExplore.setOnClickListener(v -> {
            // Optional: stay on this activity or reload
            Toast.makeText(this, "Already in Explore", Toast.LENGTH_SHORT).show();
        });

        navCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        navFavourite.setOnClickListener(v -> startActivity(new Intent(this, FavouriteActivity.class)));
        navAccount.setOnClickListener(v -> startActivity(new Intent(this, AccountActivity.class)));
    }
}
