package com.example.fantasy_cricket_application;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.shadow.ShadowRenderer;

//This screen just provides the user's with general useful information about clubs
public class Openers extends AppCompatActivity {

    private Button bgOpenersBtn;
    private Button halesowenOpenersBtn;
    private Button kidderministerOpenersBtn;
    private Button moseleyOpenersBtn;
    private Button ombersleyOpenersBtn;
    private Button shrewsburyOpenersBtn;
    private Button smethwickOpenersBtn;
    private Button wolverhamptonOpenersBtn;
    private Button backOpeners;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_openers);
        this.setTitle("Openers");//random comment

        bgOpenersBtn = findViewById(R.id.bgOpenersBtn);
        halesowenOpenersBtn = findViewById(R.id.halesOpenersBtn);
        kidderministerOpenersBtn = findViewById(R.id.kiddiOpenersBtn);
        moseleyOpenersBtn = findViewById(R.id.mosOpenersBtn);
        ombersleyOpenersBtn = findViewById(R.id.ombOpenersBtn);
        shrewsburyOpenersBtn = findViewById(R.id.shrewOpenersBtn);
        smethwickOpenersBtn = findViewById(R.id.smethOpenersBtn);
        wolverhamptonOpenersBtn = findViewById(R.id.wolvesOpenersBtn);
        backOpeners = findViewById(R.id.openersBackBtn);

        bgOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Barnt Green","Hameed Ahmed","Jack Banton","Adam Hines","Fergus Roll");
            }
        });

        halesowenOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Halesowen","Alex Kerveze","Harry Baddams","Eddie Rhodes","Alex Jordan");
            }
        });

        kidderministerOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Kidderminister","Matt Pardoe","Neil Pinner","Alex Rennie","Chris Steele");
            }
        });

        moseleyOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Moseley","Abraash Khan","Robert Yates","Ben Duckett","Phil Harris");
            }
        });

        ombersleyOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Ombersley","Joshua Dell","Taylor Cornall","Gareth Andrew","Umair Anis");
            }
        });

        shrewsburyOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Shrewsbury","George Hargrave","Will Parton","Harry Darley","Tom Winchester");
            }
        });

        smethwickOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Smethwick","Abaan Khan","Bilal Shafayat","Manraj Johal","Yasir Ali");
            }
        });

        wolverhamptonOpenersBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ShowDialog("Wolverhampton","Charlie Home","Thomas Fell","Aqab Ahmed","Kieron Patel");
            }
        });

        backOpeners.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Openers.this, HomeActivity.class));
                finish();
            }
        });


    }

    private void ShowDialog(String teamname, String batOpener1, String batOpener2, String bowlOpener1, String bowlOpener2){
        Dialog openerDialog = new Dialog(Openers.this);
        openerDialog.setCancelable(true);
        openerDialog.setContentView(R.layout.openerdialog);

        TextView openerTitle = openerDialog.findViewById(R.id.openerTitleTV);
        String title = "The openers for " + teamname + " are:";
        openerTitle.setText(title);

        TextView batsmenTV = openerDialog.findViewById(R.id.oBatsmenTV);
        String batsmenStr = batOpener1 + ", " + batOpener2;
        batsmenTV.setText(batsmenStr);

        TextView bowlersTV = openerDialog.findViewById(R.id.oBowlersTV);
        String bowlersStr = bowlOpener1 + ", " + bowlOpener2;
        bowlersTV.setText(bowlersStr);

        openerDialog.show();
    }

}