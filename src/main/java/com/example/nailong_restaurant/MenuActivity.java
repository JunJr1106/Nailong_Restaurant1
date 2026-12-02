package com.example.nailong_restaurant;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.view.View;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

public class MenuActivity extends AppCompatActivity {

    String[] names = {
            "Nailong Boba Tea",
            "Nailong Hotpot Combo",
            "Nailong Ramen",
            "Nailong Size Fruit Combo",
            "Nailong Meat"
    };

    int[] prices = {5, 50, 15, 10, 20};
    int[] quantity = new int[5];

    int[] addIds = {R.id.addBoba, R.id.addHotpot, R.id.addRamen , R.id.addFruit, R.id.addMeat};

    Button cartButton;
    String customerName;
    String reservationDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        TextView title = findViewById(R.id.menuTitle);
        TextView reservationInfo = findViewById(R.id.reservationInfo);
        Button backButton = findViewById(R.id.backButton);
        cartButton = findViewById(R.id.cartButton);

        customerName = getIntent().getStringExtra("customerName");
        reservationDate = getIntent().getStringExtra("reservationDate");
        if (customerName == null) customerName = "friend";
        if (reservationDate == null) reservationDate = "not picked";

        title.setText("Hi " + customerName + "!");
        reservationInfo.setText("Your reservation: " + reservationDate);

        for (int i = 0; i < addIds.length; i++) {
            final int index = i;
            Button addButton = findViewById(addIds[i]);
            addButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    quantity[index]++;
                    updateCartButton();
                    Toast.makeText(MenuActivity.this,
                            names[index] + " added to cart",
                            Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Cart button opens the checkout page
        cartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getTotalItems() == 0) {
                    Toast.makeText(MenuActivity.this, "Your cart is empty", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MenuActivity.this, CheckoutActivity.class);
                    intent.putExtra("customerName", customerName);
                    intent.putExtra("reservationDate", reservationDate);
                    intent.putExtra("names", names);
                    intent.putExtra("prices", prices);
                    intent.putExtra("quantities", quantity);
                    startActivity(intent);
                }
            }
        });

        // Back to the front page
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private int getTotalItems() {
        int total = 0;
        for (int q : quantity) {
            total += q;
        }
        return total;
    }

    private void updateCartButton() {
        cartButton.setText("Cart" + getTotalItems());
    }
}

