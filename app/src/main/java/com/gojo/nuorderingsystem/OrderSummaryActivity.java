package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        TextView txtCustomer = findViewById(R.id.txtCustomer);
        TextView txtItems = findViewById(R.id.txtItems);
        TextView txtOrderTotal = findViewById(R.id.txtOrderTotal);
        Button btnShareOrder = findViewById(R.id.btnShareOrder);
        Button btnBack = findViewById(R.id.btnBack);

        // Receive data (with fallbacks in case something is missing)
        String username = getIntent().getStringExtra("username");
        String items = getIntent().getStringExtra("items");
        int total = getIntent().getIntExtra("total", 0);

        if (username == null || username.isEmpty()) username = "Guest";
        if (items == null || items.isEmpty()) items = "No items selected";

        txtCustomer.setText("Customer: " + username);
        txtItems.setText(items);
        txtOrderTotal.setText("Total: ₱" + total + ".00");

        // Implicit Intent: share the actual order
        final String shareText = "My NU Ordering System Order:\n" + items
                + "\nTotal: ₱" + total + ".00\nCustomer: " + username;

        btnShareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(share, "Share Order"));
        });

        btnBack.setOnClickListener(v -> finish());
    }
}