package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HomeScreenActivity extends AppCompatActivity {

    // Declare all the + buttons (add to cart)
    private Button btnAddBanana, btnAddApple, btnAddPepper, btnAddGinger, btnAddBeef, btnAddChicken;
    private Button btnAddBeverage1, btnAddBeverage2, btnAddBeverage3, btnAddBeverage4, btnAddBeverage5, btnAddBeverage6;
    private Button btnAddEggChickenRed, btnAddEggChickenWhite, btnAddEggPasta, btnAddEggNoodless, btnAddEgg, btnAddEggNoodles;

    // Declare all the heart ImageViews (favorites)
    private ImageView heartBanana, heartApple, heartPepper, heartGinger, heartBeef, heartChicken;
    private ImageView heartBeverage1, heartBeverage2, heartBeverage3, heartBeverage4, heartBeverage5, heartBeverage6;
    private ImageView heartEggChickenRed, heartEggChickenWhite, hearteggpasta, hearteggnoodless, heartEgg, heartNoodles;

    // Bottom navigation layouts
    private LinearLayout navShop, navExplore, navCart, navFavourite, navAccount;

    // Search EditText
    private EditText searchEditText;

    // Assume you have two heart drawables: hartyy (empty) and heart_filled (filled). Add heart_filled to your drawables if needed.
    private boolean[] isFavorited = new boolean[20]; // Track favorite state for each item (initialize to false)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homescreen); // Assuming the provided XML is saved as activity_main.xml

        initializeViews();
        setupClickListeners();
        setupSearchListener();
        setupBottomNavigation();
    }

    private void initializeViews() {
        // Initialize + buttons
        btnAddBanana = findViewById(R.id.btnAddBanana);
        btnAddApple = findViewById(R.id.btnAddApple);
        btnAddPepper = findViewById(R.id.btnAddPepper);
        btnAddGinger = findViewById(R.id.btnAddGinger);
        btnAddBeef = findViewById(R.id.btnAddBeef);
        btnAddChicken = findViewById(R.id.btnAddChicken);
        btnAddBeverage1 = findViewById(R.id.btnAddBeverage1);
        btnAddBeverage2 = findViewById(R.id.btnAddBeverage2);
        btnAddBeverage3 = findViewById(R.id.btnAddBeverage3);
        btnAddBeverage4 = findViewById(R.id.btnAddBeverage4);
        btnAddBeverage5 = findViewById(R.id.btnAddBeverage5);
        btnAddBeverage6 = findViewById(R.id.btnAddBeverage6);
        btnAddEggChickenRed = findViewById(R.id.btnAddEggChickenRed);
        btnAddEggChickenWhite = findViewById(R.id.btnAddEggChickenWhite);
        btnAddEggPasta = findViewById(R.id.btnAddEggPasta);
        btnAddEggNoodless = findViewById(R.id.btnAddEggNoodless);
        btnAddEgg = findViewById(R.id.btnAddEgg);
        btnAddEggNoodles = findViewById(R.id.btnAddEggNoodles);

        // Initialize heart ImageViews
        heartBanana = findViewById(R.id.heartBanana);
        heartApple = findViewById(R.id.heartApple);
        heartPepper = findViewById(R.id.heartPepper);
        heartGinger = findViewById(R.id.heartGinger);
        heartBeef = findViewById(R.id.heartBeef);
        heartChicken = findViewById(R.id.heartChicken);
        heartBeverage1 = findViewById(R.id.heartBeverage1);
        heartBeverage2 = findViewById(R.id.heartBeverage2);
        heartBeverage3 = findViewById(R.id.heartBeverage3);
        heartBeverage4 = findViewById(R.id.heartBeverage4);
        heartBeverage5 = findViewById(R.id.heartBeverage5);
        heartBeverage6 = findViewById(R.id.heartBeverage6);
        heartEggChickenRed = findViewById(R.id.heartEggChickenRed);
        heartEggChickenWhite = findViewById(R.id.heartEggChickenWhite);
        hearteggpasta = findViewById(R.id.hearteggpasta);
        hearteggnoodless = findViewById(R.id.hearteggnoodless);
        heartEgg = findViewById(R.id.heartEgg);
        heartNoodles = findViewById(R.id.heartNoodles);

        // Bottom navigation
        navShop = findViewById(R.id.navShop);
        navExplore = findViewById(R.id.navExplore);
        navCart = findViewById(R.id.navCart);
        navFavourite = findViewById(R.id.navFavourite);
        navAccount = findViewById(R.id.navAccount);

        // Search
        searchEditText = findViewById(R.id.searchEditText);
    }

    private void setupClickListeners() {
        // Setup add to cart listeners (example: show toast, in real app, update cart list/count)
        setupAddButton(btnAddBanana, "Organic Bananas");
        setupAddButton(btnAddApple, "Red Apple");
        setupAddButton(btnAddPepper, "Bell Pepper Red");
        setupAddButton(btnAddGinger, "Ginger");
        setupAddButton(btnAddBeef, "Beef Bone");
        setupAddButton(btnAddChicken, "Broil Chicken");
        setupAddButton(btnAddBeverage1, "Diet Coke");
        setupAddButton(btnAddBeverage2, "Sprite Can");
        setupAddButton(btnAddBeverage3, "Apple and Grape Juice");
        setupAddButton(btnAddBeverage4, "Orange Juice");
        setupAddButton(btnAddBeverage5, "Coca Cola Can");
        setupAddButton(btnAddBeverage6, "Pepsi Can");
        setupAddButton(btnAddEggChickenRed, "Egg Chicken Red");
        setupAddButton(btnAddEggChickenWhite, "Egg Chicken White");
        setupAddButton(btnAddEggPasta, "Egg Pasta");
        setupAddButton(btnAddEggNoodless, "Egg Noodles"); // Note: ID has double 's'
        setupAddButton(btnAddEgg, "Mayonnaise Eggless");
        setupAddButton(btnAddEggNoodles, "Egg Noodles");

        // Setup favorite toggle listeners (example: toggle image between empty and filled heart)
        setupHeartToggle(heartBanana, 0);
        setupHeartToggle(heartApple, 1);
        setupHeartToggle(heartPepper, 2);
        setupHeartToggle(heartGinger, 3);
        setupHeartToggle(heartBeef, 4);
        setupHeartToggle(heartChicken, 5);
        setupHeartToggle(heartBeverage1, 6);
        setupHeartToggle(heartBeverage2, 7);
        setupHeartToggle(heartBeverage3, 8);
        setupHeartToggle(heartBeverage4, 9);
        setupHeartToggle(heartBeverage5, 10);
        setupHeartToggle(heartBeverage6, 11);
        setupHeartToggle(heartEggChickenRed, 12);
        setupHeartToggle(heartEggChickenWhite, 13);
        setupHeartToggle(hearteggpasta, 14);
        setupHeartToggle(hearteggnoodless, 15);
        setupHeartToggle(heartEgg, 16);
        setupHeartToggle(heartNoodles, 17);
    }

    private void setupAddButton(Button button, String itemName) {
        if (button != null) {
            button.setOnClickListener(v -> {
                // In a real app, add to a cart list, update badge, etc.
                Toast.makeText(this, itemName + " added to cart!", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void setupHeartToggle(ImageView heart, int index) {
        if (heart != null) {
            heart.setOnClickListener(v -> {
                isFavorited[index] = !isFavorited[index];
                if (isFavorited[index]) {
                    heart.setImageResource(R.drawable.hartyy); // Assume you add this drawable
                    Toast.makeText(this, "Added to favorites!", Toast.LENGTH_SHORT).show();
                } else {
                    heart.setImageResource(R.drawable.hartyy);
                    Toast.makeText(this, "Removed from favorites!", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void setupSearchListener() {
        if (searchEditText != null) {
            searchEditText.setOnClickListener(v -> {
                // Handle search: e.g., open search activity or filter products
                Toast.makeText(this, "Search functionality - implement filtering here", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void setupBottomNavigation() {
        // Basic navigation handling (in real app, replace fragments or start activities)
        if (navShop != null) {
            navShop.setOnClickListener(v -> {
                // Already on shop, maybe highlight it
                highlightNavItem(navShop);
                Toast.makeText(this, "Shop tab selected", Toast.LENGTH_SHORT).show();
            });
        }

        if (navExplore != null) {
            navExplore.setOnClickListener(v -> {
                highlightNavItem(navExplore);
                Toast.makeText(this, "Explore tab - navigate to ExploreActivity", Toast.LENGTH_SHORT).show();
                 Intent intent = new Intent(this, ExploreActivity.class);
                 startActivity(intent);
            });
        }

        if (navCart != null) {
            navCart.setOnClickListener(v -> {
                highlightNavItem(navCart);
                Toast.makeText(this, "Cart tab - navigate to CartActivity", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, CartActivity.class);
                startActivity(intent);
            });
        }

        if (navFavourite != null) {
            navFavourite.setOnClickListener(v -> {
                highlightNavItem(navFavourite);
                Toast.makeText(this, "Favorites tab - navigate to FavoritesActivity", Toast.LENGTH_SHORT).show();
                 Intent intent = new Intent(this, FavouriteActivity.class);
                 startActivity(intent);
            });
        }

        if (navAccount != null) {
            navAccount.setOnClickListener(v -> {
                highlightNavItem(navAccount);
                Toast.makeText(this, "Account tab - navigate to AccountActivity", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(this, AccountActivity.class);
                startActivity(intent);
            });
        }

        // Default highlight shop
        highlightNavItem(navShop);
    }

    private void highlightNavItem(LinearLayout selectedNav) {
        // Reset all to default, then highlight selected (e.g., change text color or background)
        // For simplicity, just toast - implement visual highlighting as needed
    }
}
