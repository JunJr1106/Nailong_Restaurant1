package com.example.nailong_restaurant;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        TextView customerInfo = findViewById(R.id.customerInfo);
        TextView orderSummary = findViewById(R.id.orderSummary);
        TextView totalText = findViewById(R.id.totalText);
        Button placeOrderButton = findViewById(R.id.placeOrderButton);
        Button backButton = findViewById(R.id.checkoutBackButton);

        String name = getIntent().getStringExtra("customerName");
        String date = getIntent().getStringExtra("reservationDate");
        String[] names = getIntent().getStringArrayExtra("names");
        int[] prices = getIntent().getIntArrayExtra("prices");
        int[] quantities = getIntent().getIntArrayExtra("quantities");

        customerInfo.setText(name + " | Reservation: " + date);

        StringBuilder summary = new StringBuilder();
        int total = 0;
        for (int i = 0; i < names.length; i++) {
            if (quantities[i] > 0) {
                int lineTotal = quantities[i] * prices[i];
                summary.append(names[i])
                        .append("  x").append(quantities[i])
                        .append("  =  $").append(lineTotal)
                        .append("\n");
                total += lineTotal;
            }
        }
        orderSummary.setText(summary.toString());
        totalText.setText("Total: $" + total);


        placeOrderButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                orderSummary.setText("Thank you, " + name + "!\nYour order is placed.\nSee you on " + date + "!");
                totalText.setText("");
                placeOrderButton.setEnabled(false);
                Toast.makeText(CheckoutActivity.this, "Order placed!", Toast.LENGTH_SHORT).show();
            }
        });


        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}


