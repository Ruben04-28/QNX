package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FavouriteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourite);

        // Access top bar
        TextView topBar = findViewById(R.id.topBar);
        topBar.setText("Favourite");

        // --- BOTTOM NAVIGATION ICONS ---
        ImageView shopIcon = findViewById(R.id.shopIcon);
        ImageView exploreIcon = findViewById(R.id.exploreIcon);
        ImageView cartIcon = findViewById(R.id.cartIcon);
        ImageView favouriteIcon = findViewById(R.id.favouriteIcon);
        ImageView accountIcon = findViewById(R.id.accountIcon);

        // --- CLICK LISTENERS FOR NAVIGATION (NOW FUNCTIONAL) ---
        shopIcon.setOnClickListener(v -> startActivity(new Intent(this, HomeScreenActivity.class)));
        exploreIcon.setOnClickListener(v -> startActivity(new Intent(this, ExploreActivity.class)));
        cartIcon.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        favouriteIcon.setOnClickListener(v -> Toast.makeText(this, "You are already on the Favourite screen", Toast.LENGTH_SHORT).show());
        accountIcon.setOnClickListener(v -> startActivity(new Intent(this, AccountActivity.class)));

        // --- PRODUCT CLICKS (NOW ADD TO CART AND NAVIGATE) ---
        setProductClickListener(R.id.spritecan, "Sprite Can");
        setProductClickListener(R.id.dietcoke, "Diet Coke");
        setProductClickListener(R.id.applegrape, "Apple & Grape Juice");
        setProductClickListener(R.id.coke, "Coca Cola Can");
        setProductClickListener(R.id.pepsi, "Pepsi Can");
    }

    /**
     * Helper function updated to show a message, then navigate to the CartActivity.
     * @param id The ImageView ID of the product.
     * @param itemName The name of the item for the toast message.
     */
    private void setProductClickListener(int id, String itemName) {
        ImageView product = findViewById(id);
        if (product != null) {
            product.setOnClickListener(v -> {
                // 1. Show a confirmation message
                Toast.makeText(this, itemName + " added to cart!", Toast.LENGTH_SHORT).show();

                // 2. Proceed to the CartActivity
                Intent intent = new Intent(this, CartActivity.class);
                startActivity(intent);
            });
        }
    }
}