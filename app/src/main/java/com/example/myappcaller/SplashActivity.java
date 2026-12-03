package com.example.myappcaller;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);   // affiche le layout du splash

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences sp = getSharedPreferences("mypref", MODE_PRIVATE);

                boolean connected = sp.getBoolean("connected", false);

                Intent i;
                if (connected) {
                    i = new Intent(SplashActivity.this, Accueil.class);
                    i.putExtra("User", sp.getString("User", ""));
                } else {
                    i = new Intent(SplashActivity.this, MainActivity.class);
                }
                startActivity(i);
                finish();

            }
        }, 3000);
    }
}