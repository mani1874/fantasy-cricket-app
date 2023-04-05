package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;

//screen which is outputted to the user when an admin update is taking place.
//This prevents them from accessing any of the main app functionality
public class UpdateHome extends AppCompatActivity {

    private Button logOut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_home);
        this.setTitle("Home");

        logOut = findViewById(R.id.updateLOBtn);

        logOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(UpdateHome.this, "Logged out", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(UpdateHome.this, MainActivity.class));
                finish();
            }
        });
    }
}