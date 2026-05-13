package com.example.kidits;

import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Pindah ke LandingPage setelah 2 detik
        new Handler().postDelayed(() -> {
            // Sementara pake finish dulu, nanti kita bikin LandingPage
            finish();
        }, 2000);
    }
}