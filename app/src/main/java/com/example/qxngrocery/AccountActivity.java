package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AccountActivity extends AppCompatActivity {

    private Button btnLogout;
    private LinearLayout orderHistory, myDetails, notifications;
    private LinearLayout navShop, navExplore, navCart, navFavourite, navAccount;
    private ImageView ivEditProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        // Initialize views
        btnLogout = findViewById(R.id.btnLogout);
        orderHistory = findViewById(R.id.orderHistory);
        myDetails = findViewById(R.id.myDetails);
        notifications = findViewById(R.id.notifications);
        ivEditProfile = findViewById(R.id.ivEditProfile);

        // Bottom navigation
        navShop = findViewById(R.id.shop);
        navExplore = findViewById(R.id.explore);
        navCart = findViewById(R.id.cart);
        navFavourite = findViewById(R.id.favourite);
        navAccount = findViewById(R.id.account);

        // Set click listeners
        setListeners();
    }

    private void setListeners() {
        // Menu items
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(AccountActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        ivEditProfile.setOnClickListener(v -> {
            Toast.makeText(this, "Edit Profile Clicked", Toast.LENGTH_SHORT).show();
        });

        orderHistory.setOnClickListener(v -> {
            Toast.makeText(this, "Order History", Toast.LENGTH_SHORT).show();
        });

        myDetails.setOnClickListener(v -> {
            Toast.makeText(this, "My Details", Toast.LENGTH_SHORT).show();
        });

        notifications.setOnClickListener(v -> {
            Toast.makeText(this, "Notifications", Toast.LENGTH_SHORT).show();
        });


        // --- BOTTOM NAVIGATION LISTENERS UPDATED ---

        navShop.setOnClickListener(v -> {
            // Toast removed from here
            startActivity(new Intent(this, HomeScreenActivity.class));
        });

        navExplore.setOnClickListener(v -> {
            // Toast removed from here
            startActivity(new Intent(this, ExploreActivity.class));
        });

        navCart.setOnClickListener(v -> {
            // Toast removed from here
            startActivity(new Intent(this, CartActivity.class));
        });

        navFavourite.setOnClickListener(v -> {
            // Toast removed from here
            startActivity(new Intent(this, FavouriteActivity.class));
        });

        navAccount.setOnClickListener(v -> {
            // Toast removed from here. Now it does nothing, which is correct
            // since you are already on the Account screen.
        });
    }
}