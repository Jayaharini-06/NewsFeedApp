package com.example.newsfeedapp;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout businessCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        businessCard = findViewById(R.id.businessCard);

        businessCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(
                        MainActivity.this,
                        "Stock Market Hits All Time High!",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}