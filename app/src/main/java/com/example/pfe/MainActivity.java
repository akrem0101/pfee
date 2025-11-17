package com.example.pfe;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pfe.utils.SharedPreferencesManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Check if user is already logged in
        SharedPreferencesManager prefsManager = new SharedPreferencesManager(this);
        
        if (prefsManager.isLoggedIn()) {
            // User is logged in, go directly to HomeActivity
            startActivity(new Intent(this, HomeActivity.class));
        } else {
            // User is not logged in, show login screen
            startActivity(new Intent(this, login.class));
        }
        
        finish();
    }
}