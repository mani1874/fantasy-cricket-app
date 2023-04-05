package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//this screen displays a team made up of the most inform players based on the previous gameweek
public class TeamOfWeek extends AppCompatActivity {

    private Button generateBtn;
    private Button teamBack;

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

    private TextView teamBat1;
    private TextView teamBat2;
    private TextView teamBat3;
    private TextView teamBat4;
    private TextView teamBowl1;
    private TextView teamBowl2;
    private TextView teamBowl3;
    private TextView teamWK;
    private TextView teamAR1;
    private TextView teamAR2;
    private TextView teamAR3;

    FirebaseFirestore db;
    FirebaseStorage storage;
    StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_of_week);
        this.setTitle("Scout's team of the week");
        generateBtn = findViewById(R.id.generateBtn);
        teamBack = findViewById(R.id.teamBack);

        imgBat1 = findViewById(R.id.imgTOWBat1);
        imgBat2 = findViewById(R.id.imgTOWBat2);
        imgBat3 = findViewById(R.id.imgTOWBat3);
        imgBat4 = findViewById(R.id.imgTOWBat4);
        imgBowl1 = findViewById(R.id.imgTOWBowl1);
        imgBowl2 = findViewById(R.id.imgTOWBowl2);
        imgBowl3 = findViewById(R.id.imgTOWBowl3);
        imgWK = findViewById(R.id.imgTOWWK);
        imgAR1 = findViewById(R.id.imgTOWAR1);
        imgAR2 = findViewById(R.id.imgTOWAR2);
        imgAR3 = findViewById(R.id.imgTOWAR3);
        teamBat1 = findViewById(R.id.teamBat1TV);
        teamBat2 = findViewById(R.id.teamBat2TV);
        teamBat3 = findViewById(R.id.teamBat3TV);
        teamBat4 = findViewById(R.id.teamBat4TV);
        teamBowl1 = findViewById(R.id.teamBowl1TV);
        teamBowl2 = findViewById(R.id.teamBowl2TV);
        teamBowl3 = findViewById(R.id.teamBowl3TV);
        teamWK = findViewById(R.id.teamWKTV);
        teamAR1 = findViewById(R.id.teamAR1TV);
        teamAR2 = findViewById(R.id.teamAR2TV);
        teamAR3 = findViewById(R.id.teamAR3TV);
        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();


        generateBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //System.out.println(HomeActivity.highestValueDocumentIDsARs);

                String bat1 = HomeActivity.highestValueDocumentIDsPlayers.get(0);
                teamBat1.setText(bat1.replaceAll("_"," "));
                String locationB1 = "playersImages/" + bat1 + ".jpg";
                storageReference = storage.getReference(locationB1);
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

                String bat2 = HomeActivity.highestValueDocumentIDsPlayers.get(1);
                teamBat2.setText(bat2.replaceAll("_"," "));
                String locationB2 = "playersImages/" + bat2 + ".jpg";
                storageReference = storage.getReference(locationB2);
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

                String bat3 = HomeActivity.highestValueDocumentIDsPlayers.get(2);
                teamBat3.setText(bat3.replaceAll("_"," "));
                String locationB3 = "playersImages/" + bat3 + ".jpg";
                storageReference = storage.getReference(locationB3);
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

                String bat4 = HomeActivity.highestValueDocumentIDsPlayers.get(3);
                teamBat4.setText(bat4.replaceAll("_"," "));
                String locationB4 = "playersImages/" + bat4 + ".jpg";
                storageReference = storage.getReference(locationB4);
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

                String bowler1 = HomeActivity.highestValueDocumentIDsBowlers.get(0);
                teamBowl1.setText(bowler1.replaceAll("_"," "));
                String locationBowl1 = "playersBowlersImages/" + bowler1 + ".jpg";
                storageReference = storage.getReference(locationBowl1);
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

                String bowler2 = HomeActivity.highestValueDocumentIDsBowlers.get(1);
                teamBowl2.setText(bowler2.replaceAll("_"," "));
                String locationBowl2 = "playersBowlersImages/" + bowler2 + ".jpg";
                storageReference = storage.getReference(locationBowl2);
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

                String bowler3 = HomeActivity.highestValueDocumentIDsBowlers.get(2);
                teamBowl3.setText(bowler3.replaceAll("_"," "));
                String locationBowl3 = "playersBowlersImages/" + bowler3 + ".jpg";
                storageReference = storage.getReference(locationBowl3);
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

                String wk = HomeActivity.highestValueDocumentIDsWKs.get(0);
                teamWK.setText(wk.replaceAll("_"," "));
                String locationWK = "playersWKImages/" + wk + ".jpg";
                storageReference = storage.getReference(locationWK);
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

                String ar1 = HomeActivity.highestValueDocumentIDsARs.get(0);
                teamAR1.setText(ar1.replaceAll("_"," "));
                String locationAR1 = "playersARImages/" + ar1 + ".jpg";
                storageReference = storage.getReference(locationAR1);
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

                String ar2 = HomeActivity.highestValueDocumentIDsARs.get(1);
                teamAR2.setText(ar2.replaceAll("_"," "));
                String locationAR2 = "playersARImages/" + ar2 + ".jpg";
                storageReference = storage.getReference(locationAR2);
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

                String ar3 = HomeActivity.highestValueDocumentIDsARs.get(2);
                teamAR3.setText(ar3.replaceAll("_"," "));
                String locationAR3 = "playersARImages/" + ar3 + ".jpg";
                storageReference = storage.getReference(locationAR3);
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
        });

        teamBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(TeamOfWeek.this, HomeActivity.class));
                finish();
            }
        });

    }
}