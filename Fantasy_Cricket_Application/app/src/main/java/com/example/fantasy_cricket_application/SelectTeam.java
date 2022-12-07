package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class SelectTeam extends AppCompatActivity {

    private Button tripleCaptain;
    private Button doublePoints;
    private Button confirmButton;

    private ImageView selBatsmen1;
    private ImageView selBatsmen2;
    private ImageView selBatsmen3;
    private ImageView selBatsmen4;

    private ImageView selBowler1;
    private ImageView selBowler2;
    private ImageView selBowler3;

    private ImageView selWK;
    private ImageView selAR1;
    private ImageView selAR2;
    private ImageView selAR3;

    private TextView txtBat1;
    private TextView txtBat2;
    private TextView txtBat3;
    private TextView txtBat4;

    private TextView txtBowl1;
    private TextView txtBowl2;
    private TextView txtBowl3;

    private TextView txtWK;
    private TextView txtAR1;
    private TextView txtAR2;
    private TextView txtAR3;
    private TextView txtCapName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_team);

        //need to initialise the variables above

    }
}