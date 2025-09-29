package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SearchActivity extends AppCompatActivity {

    private EditText searchEditText;
    private ImageView searchIcon, clearButton, filterIcon;
    private LinearLayout shop, explore, cart, favourite, account;
    private TextView emptyStateText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search); // <-- your XML filename

        // 🔎 Search bar
        searchEditText = findViewById(R.id.search_edit_text);
        searchIcon = findViewById(R.id.search_icon);
        clearButton = findViewById(R.id.search_clear_button);
        filterIcon = findViewById(R.id.filter_icon);
        emptyStateText = findViewById(R.id.empty_state_text);

        // Bottom navigation
        shop = findViewById(R.id.shop);
        explore = findViewById(R.id.explore);
        cart = findViewById(R.id.cart);
        favourite = findViewById(R.id.favourite);
        account = findViewById(R.id.account);

        // 🔎 Handle search icon click
        searchIcon.setOnClickListener(v -> performSearch());

        // 🔎 Handle keyboard "Search" action
        searchEditText.setOnEditorActionListener((TextView v, int actionId, KeyEvent event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                            && event.getAction() == KeyEvent.ACTION_DOWN)) {
                performSearch();
                return true;
            }
            return false;
        });

        // ❌ Clear button
        clearButton.setOnClickListener(v -> {
            searchEditText.setText("");
            clearButton.setVisibility(View.GONE);
            emptyStateText.setText("Enter a keyword to get started.");
        });

        // Show/hide clear button when typing
        searchEditText.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                clearButton.setVisibility(s.length() > 0 ? View.VISIBLE : View.GONE);
            }
            @Override
            public void afterTextChanged(android.text.Editable s) { }
        });

        // ⚙️ Filter icon click
        filterIcon.setOnClickListener(v ->
                Toast.makeText(this, "Open filter screen here", Toast.LENGTH_SHORT).show()
        );

        // ⬇️ Bottom navigation
        shop.setOnClickListener(v ->
                Toast.makeText(this, "Go to Shop", Toast.LENGTH_SHORT).show()
        );

        explore.setOnClickListener(v ->
                Toast.makeText(this, "Already in Explore", Toast.LENGTH_SHORT).show()
        );

        cart.setOnClickListener(v ->
                Toast.makeText(this, "Go to Cart", Toast.LENGTH_SHORT).show()
        );

        favourite.setOnClickListener(v ->
                Toast.makeText(this, "Go to Favourites", Toast.LENGTH_SHORT).show()
        );

        account.setOnClickListener(v ->
                Toast.makeText(this, "Go to Account", Toast.LENGTH_SHORT).show()
        );
    }

    private void performSearch() {
        String query = searchEditText.getText().toString().trim();
        if (query.isEmpty()) {
            Toast.makeText(this, "Please enter something to search", Toast.LENGTH_SHORT).show();
        } else {
            emptyStateText.setText("Searching for: " + query);
            // 👉 Replace with your search logic (API, DB, filter, etc.)
            Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();
        }
    }
}
