package com.example.qxngrocery;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PlaceOrderActivity extends AppCompatActivity {

    // Declare views
    private TextView qtyPepper, qtyEgg, totalCost;
    private Button btnMinusPepper, btnPlusPepper, btnMinusEgg, btnPlusEgg, btnPlaceOrder;

    // Prices (you can change these)
    private final double pepperPrice = 4.99;
    private final double eggPrice = 1.99;

    // Quantities
    private int pepperQty = 1;
    private int eggQty = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_placeorder); // use your XML file name (rename if needed)

        // Find views
        qtyPepper = findViewById(R.id.txt_qty_pepper);
        qtyEgg = findViewById(R.id.txt_qty_egg);
        totalCost = findViewById(R.id.txt_total_cost);

        btnMinusPepper = findViewById(R.id.btn_minus_pepper);
        btnPlusPepper = findViewById(R.id.btn_plus_pepper);
        btnMinusEgg = findViewById(R.id.btn_minus_egg);
        btnPlusEgg = findViewById(R.id.btn_plus_egg);
        btnPlaceOrder = findViewById(R.id.btn_place_order);

        // Update UI with starting values
        updateTotal();

        // Bell Pepper qty handlers
        btnMinusPepper.setOnClickListener(v -> {
            if (pepperQty > 0) {
                pepperQty--;
                qtyPepper.setText(String.valueOf(pepperQty));
                updateTotal();
            }
        });

        btnPlusPepper.setOnClickListener(v -> {
            pepperQty++;
            qtyPepper.setText(String.valueOf(pepperQty));
            updateTotal();
        });

        // Egg qty handlers
        btnMinusEgg.setOnClickListener(v -> {
            if (eggQty > 0) {
                eggQty--;
                qtyEgg.setText(String.valueOf(eggQty));
                updateTotal();
            }
        });

        btnPlusEgg.setOnClickListener(v -> {
            eggQty++;
            qtyEgg.setText(String.valueOf(eggQty));
            updateTotal();
        });

        // Place Order button
        btnPlaceOrder.setOnClickListener(v -> {
            String message = "Order placed: " + pepperQty + " Bell Pepper(s) & " + eggQty + " Egg Chicken Red(s)";
            Toast.makeText(PlaceOrderActivity.this, message, Toast.LENGTH_LONG).show();
        });
    }

    // Method to update total cost
    private void updateTotal() {
        double total = (pepperQty * pepperPrice) + (eggQty * eggPrice);
        totalCost.setText("₱" + String.format("%.2f", total));
    }
}
