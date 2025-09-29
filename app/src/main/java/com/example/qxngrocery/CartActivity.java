package com.example.qxngrocery;

import android.annotation.SuppressLint;
import android.content.Intent; // Added for navigation
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast; // Added for navigation feedback

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    // Quantities
    private int qtyPepper = 1, qtyEgg = 1, qtyBanana = 1, qtyGinger = 1;

    // Product Views
    private TextView txtQtyPepper, txtQtyEgg, txtQtyBanana, txtQtyGinger;
    private Button btnPlusPepper, btnMinusPepper, btnPlusEgg, btnMinusEgg;
    private Button btnPlusBanana, btnMinusBanana, btnPlusGinger, btnMinusGinger;
    private ImageView btnRemovePepper, btnRemoveEgg, btnRemoveBanana, btnRemoveGinger;
    private LinearLayout pepperRow, eggRow, bananaRow, gingerRow;

    // --- 1. DECLARE BOTTOM NAVIGATION VIEWS ---
    private LinearLayout navShop, navExplore, navCart, navFavourite, navAccount;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // (Existing product initialization code remains unchanged)
        // ==== PEPPER ====
        txtQtyPepper = findViewById(R.id.txtQtyPepper);
        btnPlusPepper = findViewById(R.id.btnPlusPepper);
        btnMinusPepper = findViewById(R.id.btnMinusPepper);
        btnRemovePepper = findViewById(R.id.btnRemovePepper);
        pepperRow = findViewById(R.id.pepperRow);
        // ... (and so on for other products)
        txtQtyEgg = findViewById(R.id.txtQtyEgg);
        btnPlusEgg = findViewById(R.id.btnPlusEgg);
        btnMinusEgg = findViewById(R.id.btnMinusEgg);
        btnRemoveEgg = findViewById(R.id.btnRemoveEgg);
        eggRow = findViewById(R.id.eggRow);
        txtQtyBanana = findViewById(R.id.txtQtyBanana);
        btnPlusBanana = findViewById(R.id.btnPlusBanana);
        btnMinusBanana = findViewById(R.id.btnMinusBanana);
        btnRemoveBanana = findViewById(R.id.btnRemoveBanana);
        bananaRow = findViewById(R.id.bananaRow);
        txtQtyGinger = findViewById(R.id.txtQtyGinger);
        btnPlusGinger = findViewById(R.id.btnPlusGinger);
        btnMinusGinger = findViewById(R.id.btnMinusGinger);
        btnRemoveGinger = findViewById(R.id.btnRemoveGinger);
        gingerRow = findViewById(R.id.gingerRow);

        // (Existing click listeners for products remain unchanged)
        btnPlusPepper.setOnClickListener(v -> {
            qtyPepper++;
            txtQtyPepper.setText(String.valueOf(qtyPepper));
        });
        btnMinusPepper.setOnClickListener(v -> {
            if (qtyPepper > 1) {
                qtyPepper--;
                txtQtyPepper.setText(String.valueOf(qtyPepper));
            }
        });
        btnRemovePepper.setOnClickListener(v -> pepperRow.setVisibility(View.GONE));
        // ... (and so on for other products)
        btnPlusEgg.setOnClickListener(v -> {
            qtyEgg++;
            txtQtyEgg.setText(String.valueOf(qtyEgg));
        });
        btnMinusEgg.setOnClickListener(v -> {
            if (qtyEgg > 1) {
                qtyEgg--;
                txtQtyEgg.setText(String.valueOf(qtyEgg));
            }
        });
        btnRemoveEgg.setOnClickListener(v -> eggRow.setVisibility(View.GONE));
        btnPlusBanana.setOnClickListener(v -> {
            qtyBanana++;
            txtQtyBanana.setText(String.valueOf(qtyBanana));
        });
        btnMinusBanana.setOnClickListener(v -> {
            if (qtyBanana > 1) {
                qtyBanana--;
                txtQtyBanana.setText(String.valueOf(qtyBanana));
            }
        });
        btnRemoveBanana.setOnClickListener(v -> bananaRow.setVisibility(View.GONE));
        btnPlusGinger.setOnClickListener(v -> {
            qtyGinger++;
            txtQtyGinger.setText(String.valueOf(qtyGinger));
        });
        btnMinusGinger.setOnClickListener(v -> {
            if (qtyGinger > 1) {
                qtyGinger--;
                txtQtyGinger.setText(String.valueOf(qtyGinger));
            }
        });
        btnRemoveGinger.setOnClickListener(v -> gingerRow.setVisibility(View.GONE));

        // --- 2. INITIALIZE BOTTOM NAVIGATION VIEWS ---
        // (Assuming your layout file has a bottom nav with these IDs)
        navShop = findViewById(R.id.shop);
        navExplore = findViewById(R.id.explore);
        navCart = findViewById(R.id.cart);
        navFavourite = findViewById(R.id.favourite);
        navAccount = findViewById(R.id.account);

        // --- 3. SET CLICK LISTENERS FOR BOTTOM NAVIGATION ---
        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        navShop.setOnClickListener(v -> startActivity(new Intent(this, HomeScreenActivity.class)));
        navExplore.setOnClickListener(v -> startActivity(new Intent(this, ExploreActivity.class)));
        navCart.setOnClickListener(v -> Toast.makeText(this, "You are already on the Cart screen", Toast.LENGTH_SHORT).show());
        navFavourite.setOnClickListener(v -> startActivity(new Intent(this, FavouriteActivity.class)));
        navAccount.setOnClickListener(v -> startActivity(new Intent(this, AccountActivity.class)));
    }
}