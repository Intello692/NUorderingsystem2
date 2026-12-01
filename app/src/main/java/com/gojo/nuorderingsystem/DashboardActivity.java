package com.gojo.nuorderingsystem;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;
import android.widget.CheckBox;
import android.widget.Toast;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_dashboard);

        CheckBox checkBurger = findViewById(R.id.checkBurger);
        CheckBox checkFries = findViewById(R.id.checkFries);
        CheckBox checkIcedTea = findViewById(R.id.checkIcedTea);
        Button btnShare = findViewById(R.id.btnShare);

        btnShare.setOnClickListener(v -> {
            StringBuilder order = new StringBuilder();
            order.append("My NU Ordering System Order:\n");
            boolean hasOrder = false;
            if (checkBurger.isChecked()) {
                order.append("Burger - ₱65\n");
                hasOrder = true;
            }
            if (checkFries.isChecked()) {
                order.append("Fries - ₱45\n");
                hasOrder = true;
            }
            if (checkIcedTea.isChecked()) {
                order.append("Iced Tea - ₱35\n");
                hasOrder = true;
            }
            if (!hasOrder) {
                Toast.makeText(this,
                        "Please select at least one food item.",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    order.toString()
            );
            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Order"
            ));
        });

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        String username = getIntent()
                .getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");
        };
    }