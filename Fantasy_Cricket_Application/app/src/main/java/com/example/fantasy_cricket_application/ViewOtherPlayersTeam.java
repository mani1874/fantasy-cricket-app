package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.io.IOException;

//this allows users to view the teams of users in a league they are competing in depending on the stage of the gameweek
public class ViewOtherPlayersTeam extends AppCompatActivity {

    private Button homeBtn;
    private TextView viewTeamName;
    private TextView bat1;
    private TextView bat2;
    private TextView bat3;
    private TextView bat4;
    private TextView bowl1;
    private TextView bowl2;
    private TextView bowl3;
    private TextView wicketKeeper;
    private TextView ar1;
    private TextView ar2;
    private TextView ar3;

    private ImageView imgBat1;
    private ImageView imgBat2;
    private ImageView imgBat3;
    private ImageView imgBat4;
    private ImageView imgBowl1;
    private ImageView imgBowl2;
    private ImageView imgBowl3;
    private ImageView imgWK;
    private ImageView imgAR1;
    private ImageView imgAR2;
    private ImageView imgAR3;

    private String username;
    FirebaseFirestore db;
    FirebaseStorage storage;
    StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_other_players_team);
        this.setTitle("View team");

        homeBtn = findViewById(R.id.viewTeamHomeBtn);
        viewTeamName = findViewById(R.id.viewTeamNameTV);
        bat1 = findViewById(R.id.viewTeamBat1TV);
        bat2 = findViewById(R.id.viewTeamBat2TV);
        bat3 = findViewById(R.id.viewTeamBat3TV);
        bat4 = findViewById(R.id.viewTeamBat4TV);
        bowl1 = findViewById(R.id.viewTeamBowl1TV);
        bowl2 = findViewById(R.id.viewTeamBowl2TV);
        bowl3 = findViewById(R.id.viewTeamBowl3TV);
        wicketKeeper = findViewById(R.id.viewTeamWKTV);
        ar1 = findViewById(R.id.viewTeamAR1TV);
        ar2 = findViewById(R.id.viewTeamAR2TV);
        ar3 = findViewById(R.id.viewTeamAR3TV);

        imgBat1 = findViewById(R.id.viewTeamBat1Img);
        imgBat2 = findViewById(R.id.viewTeamBat2Img);
        imgBat3 = findViewById(R.id.viewTeamBat3Img);
        imgBat4 = findViewById(R.id.viewTeamBat4Img);
        imgBowl1 = findViewById(R.id.viewTeamBowl1Img);
        imgBowl2 = findViewById(R.id.viewTeamBowl2Img);
        imgBowl3 = findViewById(R.id.viewTeamBowl3Img);
        imgWK = findViewById(R.id.viewTeamWKImg);
        imgAR1 = findViewById(R.id.viewTeamAR1Img);
        imgAR2 = findViewById(R.id.viewTeamAR2Img);
        imgAR3 = findViewById(R.id.viewTeamAR3Img);

        username = getIntent().getStringExtra("username");
        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
        viewTeamName.setText(username);

        SetBatsmenData();
        SetBowlerData();
        SetAllRounderData();
        SetWKData();

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ViewOtherPlayersTeam.this, ViewLeague.class);
                startActivity(intent);
                finish();
            }
        });

    }

    private void SetBatsmenData(){
        db.collection("teams").document(username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("batsmen1")) != null){
                    String b1 = ds.getString("batsmen1");
                    bat1.setText(b1.replaceAll("_"," "));
                    String location = "playersImages/" + b1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBat1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen2")) != null){
                    String b2 = ds.getString("batsmen2");
                    bat2.setText(b2.replaceAll("_"," "));
                    String location = "playersImages/" + b2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBat2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen3")) != null){
                    String b3 = ds.getString("batsmen3");
                    bat3.setText(b3.replaceAll("_"," "));
                    String location = "playersImages/" + b3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBat3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen4")) != null){
                    String b4 = ds.getString("batsmen4");
                    bat4.setText(b4.replaceAll("_"," "));
                    String location = "playersImages/" + b4 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBat4.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }
        });
    }

    private void SetBowlerData(){
        db.collection("teams").document(username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("bowler1")) != null){
                    String bwl1 = ds.getString("bowler1");
                    bowl1.setText(bwl1.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bwl1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBowl1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("bowler2")) != null){
                    String bwl2 = ds.getString("bowler2");
                    bowl2.setText(bwl2.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bwl2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBowl2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("bowler3")) != null){
                    String bwl3 = ds.getString("bowler3");
                    bowl3.setText(bwl3.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bwl3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgBowl3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }
        });
    }

    private void SetAllRounderData(){
        db.collection("teams").document(username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("allRounder1")) != null){
                    String allrounder1 = ds.getString("allRounder1");
                    ar1.setText(allrounder1.replaceAll("_"," "));
                    String location = "playersARImages/" + allrounder1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgAR1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("allRounder2")) != null){
                    String allrounder2 = ds.getString("allRounder2");
                    ar2.setText(allrounder2.replaceAll("_"," "));
                    String location = "playersARImages/" + allrounder2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgAR2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("allRounder3")) != null){
                    String allrounder3 = ds.getString("allRounder3");
                    ar3.setText(allrounder3.replaceAll("_"," "));
                    String location = "playersARImages/" + allrounder3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgAR3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }
        });
    }

    private void SetWKData(){
        db.collection("teams").document(username).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("wicketKeeper")) != null){
                    String wk = ds.getString("wicketKeeper");
                    wicketKeeper.setText(wk.replaceAll("_"," "));
                    String location = "playersWKImages/" + wk + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imgWK.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

}