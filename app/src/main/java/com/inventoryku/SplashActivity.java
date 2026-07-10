package com.inventoryku;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.inventoryku.session.SessionManager;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 2000);

        new Handler().postDelayed(() -> {

            SessionManager session =
                    new SessionManager(SplashActivity.this);

            if(session.isLogin()){

                startActivity(new Intent(
                        SplashActivity.this,
                        MainActivity.class));

            }else{

                startActivity(new Intent(
                        SplashActivity.this,
                        LoginActivity.class));

            }

            finish();

        },2000);
    }
}