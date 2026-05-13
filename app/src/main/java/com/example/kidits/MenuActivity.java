package com.example.kidits;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnGame1 = findViewById(R.id.btnGame1);
        Button btnGame2 = findViewById(R.id.btnGame2);
        Button btnGame3 = findViewById(R.id.btnGame3);
        Button btnGame4 = findViewById(R.id.btnGame4);

        btnGame1.setOnClickListener(v -> Toast.makeText(this, "Game 1: Cocok Warna", Toast.LENGTH_SHORT).show());
        btnGame2.setOnClickListener(v -> Toast.makeText(this, "Game 2: Hitung Buah", Toast.LENGTH_SHORT).show());
        btnGame3.setOnClickListener(v -> Toast.makeText(this, "Game 3: Urut Angka", Toast.LENGTH_SHORT).show());
        btnGame4.setOnClickListener(v -> Toast.makeText(this, "Game 4: Puzzle", Toast.LENGTH_SHORT).show());
    }
}