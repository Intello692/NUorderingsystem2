package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class DashboardActivity extends AppCompatActivity {

    private static final int PRICE_ESPRESSO = 50;
    private static final int PRICE_AMERICANO = 120;
    private static final int PRICE_CARAMEL_LATTE = 150;
    private static final int PRICE_MATCHA = 180;
    private static final int PRICE_HOT_CHOCOLATE = 150;
    private static final int PRICE_STRAWBERRY_LATTE = 130;
    private static final int PRICE_MOCHA = 125;

    private CheckBox checkEspresso, checkAmericano, checkCaramelLatte, checkMatcha, checkHotChocolate, checkStrawberryLatte, checkMocha;
    private TextView txtTotal;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Connect views
        TextView txtWelcome = findViewById(R.id.txtWelcome);
        txtTotal = findViewById(R.id.txtTotal);
        checkEspresso = findViewById(R.id.checkEspresso);
        checkAmericano = findViewById(R.id.checkAmericano);
        checkCaramelLatte = findViewById(R.id.checkCaramelLatte);
        checkMatcha = findViewById(R.id.checkMatcha);
        checkHotChocolate = findViewById(R.id.checkHotChocolate);
        checkStrawberryLatte = findViewById(R.id.checkStrawberryLatte);
        checkMocha = findViewById(R.id.checkMocha);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnViewOrder = findViewById(R.id.btnViewOrder);

        // Receive username from MainActivity
        username = getIntent().getStringExtra("username");
        if (username == null || username.isEmpty()) {
            username = "Guest";
        }
        txtWelcome.setText("Welcome, " + username + "!");

        // Tapping anywhere on a card toggles its checkbox
        setupCard(R.id.cardEspresso, checkEspresso);
        setupCard(R.id.cardAmericano, checkAmericano);
        setupCard(R.id.cardCaramelLatte, checkCaramelLatte);
        setupCard(R.id.cardMatcha, checkMatcha);
        setupCard(R.id.cardHotChocolate, checkHotChocolate);
        setupCard(R.id.cardStrawberryLatte, checkStrawberryLatte);
        setupCard(R.id.cardMocha, checkMocha);

        // Reset button: clear all selections (the total updates automatically)
        btnReset.setOnClickListener(v -> {
            checkEspresso.setChecked(false);
            checkAmericano.setChecked(false);
            checkCaramelLatte.setChecked(false);
            checkMatcha.setChecked(false);
            checkHotChocolate.setChecked(false);
            checkStrawberryLatte.setChecked(false);
            checkMocha.setChecked(false);
            Toast.makeText(this, "Order cleared", Toast.LENGTH_SHORT).show();
        });

        // View Order button: send the order to OrderSummaryActivity
        btnViewOrder.setOnClickListener(v -> {
            String items = buildOrderText();
            if (items.isEmpty()) {
                Toast.makeText(this, "Please select at least one food item.",
                        Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("items", items);
            intent.putExtra("total", calculateTotal());
            startActivity(intent);
        });

        updateTotal();
    }

    private void setupCard(int cardId, CheckBox checkBox) {
        MaterialCardView card = findViewById(cardId);
        card.setOnClickListener(v -> checkBox.setChecked(!checkBox.isChecked()));
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            card.setStrokeColor(getColor(isChecked ? R.color.nu_gold : android.R.color.transparent));
            card.setStrokeWidth(isChecked ? 4 : 0);
            updateTotal();
        });
    }

    private int calculateTotal() {
        int total = 0;
        if (checkEspresso.isChecked()) total += PRICE_ESPRESSO;
        if (checkAmericano.isChecked()) total += PRICE_AMERICANO;
        if (checkCaramelLatte.isChecked()) total += PRICE_CARAMEL_LATTE;
        if (checkMatcha.isChecked()) total += PRICE_MATCHA;
        if (checkHotChocolate.isChecked()) total += PRICE_HOT_CHOCOLATE;
        if (checkStrawberryLatte.isChecked()) total += PRICE_STRAWBERRY_LATTE;
        if (checkMocha.isChecked()) total += PRICE_MOCHA;
        return total;
    }

    private void updateTotal() {
        txtTotal.setText("Total: ₱" + calculateTotal() + ".00");
    }

    private String buildOrderText() {
        StringBuilder sb = new StringBuilder();
        if (checkEspresso.isChecked()) sb.append("Espresso - ₱50\n");
        if (checkAmericano.isChecked()) sb.append("Americano - ₱120\n");
        if (checkCaramelLatte.isChecked()) sb.append("Caramel Latte - ₱150\n");
        if (checkMatcha.isChecked()) sb.append("Matcha - ₱180\n");
        if (checkHotChocolate.isChecked()) sb.append("Hot Chocolate - ₱150\n");
        if (checkStrawberryLatte.isChecked()) sb.append("Strawberry Latte - ₱130\n");
        if (checkMocha.isChecked()) sb.append("Mocha - ₱125\n");
        return sb.toString().trim();
    }
}