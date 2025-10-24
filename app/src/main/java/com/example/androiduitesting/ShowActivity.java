package com.example.androiduitesting;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {
    public static final String EXTRA_CITY = "city_name";

    @Override protected  void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        // takes the city name that was passed from main using intent
        String city = getIntent().getStringExtra(EXTRA_CITY);

        // finds textview from layout
        TextView tv = findViewById(R.id.text_city_name);
        // if no city sets empty string
        tv.setText(city == null ? "" : city);

        Button back = findViewById(R.id.button_back);
        // goes back to main activity
        back.setOnClickListener(v-> finish());

    }
}
