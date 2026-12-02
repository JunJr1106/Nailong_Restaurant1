package com.example.nailong_restaurant;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.CalendarView;
import android.widget.Button;
import android.view.View;
import android.content.Intent;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    String pickDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        TextView welcomeText = findViewById(R.id.welcomeText);
        TextView reservationText = findViewById(R.id.reservationText);
        CalendarView calendarView = findViewById(R.id.calendarView);
        EditText nameInput = findViewById(R.id.nameInput);
        Button enterButton  = findViewById(R.id.enterButton);
        Button menuButton  = findViewById(R.id.menuButton);

        enterButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                String name = nameInput.getText().toString().trim();
                if(name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                } else {
                    welcomeText.setText("Welcome, " + name + "!");
            }
        }
        });

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                Calendar today = Calendar.getInstance();
                pickDate = (today.get(Calendar.MONTH) + 1) + "/" + today.get(Calendar.DAY_OF_MONTH) + "/" + today.get(Calendar.YEAR);
                reservationText.setText("Table reserved for " + pickDate);
            }
        });

        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString().trim();
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                } else if (pickDate.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please pick a date", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                    intent.putExtra("customerName", name);
                    intent.putExtra("reservartionDate", pickDate);
                    startActivity(intent);
                }
            }
        });
    }
}