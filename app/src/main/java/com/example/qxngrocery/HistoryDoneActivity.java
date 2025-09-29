package com.example.qxngrocery;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryDoneActivity extends AppCompatActivity {

    private TextView tabProcess, tabDone, tabUnderline;
    private View tabUnderlineView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historydone); // Replace with your actual layout filename

        ImageView backArrow = findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(v -> {
            // You can finish the activity or do other back navigation
            finish();
        });

        tabProcess = findViewById(R.id.tab_process);
        tabDone = findViewById(R.id.tab_done);
        tabUnderlineView = findViewById(R.id.tab_underline);

        setupTabs();
    }

    private void setupTabs() {
        tabProcess.setOnClickListener(v -> {
            selectTab("process");
        });

        tabDone.setOnClickListener(v -> {
            selectTab("done");
        });

        // Set initial tab
        selectTab("done");
    }

    private void selectTab(String tab) {
        if (tab.equals("process")) {
            tabProcess.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            tabDone.setTextColor(getResources().getColor(android.R.color.darker_gray));
            moveUnderlineTo(tabProcess);
            Toast.makeText(this, "Process Tab Selected", Toast.LENGTH_SHORT).show();
        } else {
            tabDone.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            tabProcess.setTextColor(getResources().getColor(android.R.color.darker_gray));
            moveUnderlineTo(tabDone);
            Toast.makeText(this, "Done Tab Selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void moveUnderlineTo(View tab) {
        tabUnderlineView.post(() -> {
            int start = tab.getLeft();
            int width = tab.getWidth();

            // Set underline width and position
            tabUnderlineView.getLayoutParams().width = width;
            tabUnderlineView.setX(start);
            tabUnderlineView.requestLayout();
        });
    }
}
