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
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import org.checkerframework.checker.units.qual.A;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ViewGWPoints extends AppCompatActivity {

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

    private TextView txtBat1Name;
    private TextView txtBat2Name;
    private TextView txtBat3Name;
    private TextView txtBat4Name;
    private TextView txtBowl1Name;
    private TextView txtBowl2Name;
    private TextView txtBowl3Name;
    private TextView txtWKName;
    private TextView txtAR1Name;
    private TextView txtAR2Name;
    private TextView txtAR3Name;

    private TextView txtB1Points;
    private TextView txtB2Points;
    private TextView txtB3Points;
    private TextView txtB4Points;
    private TextView txtBL1Points;
    private TextView txtBL2Points;
    private TextView txtBL3Points;
    private TextView txtWKPoints;
    private TextView txtARPoints1;
    private TextView txtARPoints2;
    private TextView txtARPoints3;

    private ArrayList<TextView> tvBatPoints;
    private ArrayList<TextView> tvBowlPoints;
    private ArrayList<TextView> tvARPoints;
    private ArrayList<TextView> tvWKPoints;
    private Button viewHome;

    FirebaseFirestore db;
    FirebaseStorage storage;
    StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_gwpoints);
        this.setTitle("View gameweek points");
        imgBat1 = findViewById(R.id.imgBat1);
        imgBat2 = findViewById(R.id.imgBat2);
        imgBat3 = findViewById(R.id.imgBat3);
        imgBat4 = findViewById(R.id.imgBat4);
        imgBowl1 = findViewById(R.id.imgBowl1);
        imgBowl2 = findViewById(R.id.imgBowl2);
        imgBowl3 = findViewById(R.id.imgBowl3);
        imgWK = findViewById(R.id.imgWK);
        imgAR1 = findViewById(R.id.imgAR1);
        imgAR2 = findViewById(R.id.imgAR2);
        imgAR3 = findViewById(R.id.imgAR3);

        txtBat1Name = findViewById(R.id.txtViewBat1);
        txtBat2Name = findViewById(R.id.txtViewBat2);
        txtBat3Name = findViewById(R.id.txtViewBat3);
        txtBat4Name = findViewById(R.id.txtViewBat4);
        txtBowl1Name = findViewById(R.id.txtViewBowl1);
        txtBowl2Name = findViewById(R.id.txtViewBowl2);
        txtBowl3Name = findViewById(R.id.txtViewBowl3);
        txtWKName = findViewById(R.id.txtViewWK);
        txtAR1Name = findViewById(R.id.txtViewAR1);
        txtAR2Name = findViewById(R.id.txtViewAR2);
        txtAR3Name = findViewById(R.id.txtViewAR3);

        txtB1Points = findViewById(R.id.txtB1Points);
        txtB2Points = findViewById(R.id.txtB2Points);
        txtB3Points = findViewById(R.id.txtB3Points);
        txtB4Points = findViewById(R.id.txtB4Points);
        txtBL1Points = findViewById(R.id.txtBLPoints1);
        txtBL2Points = findViewById(R.id.txtBLPoints2);
        txtBL3Points = findViewById(R.id.txtBLPoints3);
        txtWKPoints = findViewById(R.id.txtWKPoints);
        txtARPoints1 = findViewById(R.id.txtARPoints1);
        txtARPoints2 = findViewById(R.id.txtARPoints2);
        txtARPoints3 = findViewById(R.id.txtARPoints3);
        viewHome = findViewById(R.id.viewHometBtn);
        tvBatPoints = new ArrayList<>(Arrays.asList(txtB1Points,txtB2Points,txtB3Points,txtB4Points));
        tvBowlPoints = new ArrayList<>(Arrays.asList(txtBL1Points,txtBL2Points,txtBL3Points));
        tvARPoints = new ArrayList<>(Arrays.asList(txtARPoints1,txtARPoints2,txtARPoints3));
        tvWKPoints = new ArrayList<>(Arrays.asList(txtWKPoints));


        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        db.collection("teams").document(LoginActivity.getEmail()).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();


                if ((ds.getString("batsmen1") != null)){
                    String bat1 = ds.getString("batsmen1");
                    txtBat1Name.setText(bat1.replaceAll("_"," "));
                    String location = "playersImages/" + bat1 + ".jpg";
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
                    String bat2 = ds.getString("batsmen2");
                    txtBat2Name.setText(bat2.replaceAll("_"," "));
                    String location = "playersImages/" + bat2 + ".jpg";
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
                    String bat3 = ds.getString("batsmen3");
                    txtBat3Name.setText(bat3.replaceAll("_"," "));
                    String location = "playersImages/" + bat3 + ".jpg";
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
                    String bat4 = ds.getString("batsmen4");
                    txtBat4Name.setText(bat4.replaceAll("_"," "));
                    String location = "playersImages/" + bat4 + ".jpg";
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

                if ((ds.getString("bowler1")) != null){
                    String bowler1 = ds.getString("bowler1");
                    txtBowl1Name.setText(bowler1.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowler1 + ".jpg";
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
                    String bowler2 = ds.getString("bowler2");
                    txtBowl2Name.setText(bowler2.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowler2 + ".jpg";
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
                    String bowler3 = ds.getString("bowler3");
                    txtBowl3Name.setText(bowler3.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowler3 + ".jpg";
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

                if ((ds.getString("wicketKeeper")) != null){
                    String wk = ds.getString("wicketKeeper");
                    txtWKName.setText(wk.replaceAll("_"," "));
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

                if ((ds.getString("allRounder1")) != null){
                    String ar1 = ds.getString("allRounder1");
                    txtAR1Name.setText(ar1.replaceAll("_"," "));
                    String location = "playersARImages/" + ar1 + ".jpg";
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
                    String ar2 = ds.getString("allRounder2");
                    txtAR2Name.setText(ar2.replaceAll("_"," "));
                    String location = "playersARImages/" + ar2 + ".jpg";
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
                    String ar3 = ds.getString("allRounder3");
                    txtAR3Name.setText(ar3.replaceAll("_"," "));
                    String location = "playersARImages/" + ar3 + ".jpg";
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

        try {
            LoadBatsmenData(HomeActivity.playersListUnderscore.subList(3,7));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            LoadBowlerData(HomeActivity.playersListUnderscore.subList(7,10));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        try {
            LoadARData(HomeActivity.playersListUnderscore.subList(0,3));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        LoadWKData(HomeActivity.playersListUnderscore.subList(10,11));

        viewHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewGWPoints.this, HomeActivity.class));
                finish();
            }
        });

    }

    private void LoadBatsmenData(List listBat) throws InterruptedException {
        final int[] iBat = {0};
        for (int i=0;i < listBat.size();i++){
            Thread.sleep(50);
            //System.out.println(listBat.get(i));
            db.collection("players").document((String)listBat.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String batterPoints = ds.getString("gwPoints");
                    System.out.println(batterPoints);
                    tvBatPoints.get(iBat[0]).setText(batterPoints);
                    iBat[0]++;
                }
            });
        }
    }

    private void LoadBowlerData(List listBowl) throws InterruptedException {
        final int[] iBowl = {0};
        for (int i=0;i < listBowl.size();i++){
            Thread.sleep(50);
            db.collection("playersBowlers").document((String)listBowl.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String bowlerPoints = ds.getString("gwPoints");
                    tvBowlPoints.get(iBowl[0]).setText(bowlerPoints);
                    iBowl[0]++;
                }
            });
        }
    }

    private void LoadARData(List listAR) throws InterruptedException {
        final int[] iAR = {0};
        for (int i=0;i < listAR.size();i++){
            Thread.sleep(50);
            db.collection("playersAllRounders").document((String) listAR.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String arPoints = ds.getString("gwPoints");
                    tvARPoints.get(iAR[0]).setText(arPoints);
                    iAR[0]++;
                }
            });
        }
    }

    private void LoadWKData(List listWK) {
        final int[] iWK = {0};
        for (int i=0;i < listWK.size();i++){
            //Thread.sleep(50);
            db.collection("playersWKs").document((String) listWK.get(i)).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    DocumentSnapshot ds = task.getResult();
                    String wkPoints = ds.getString("gwPoints");
                    tvWKPoints.get(iWK[0]).setText(wkPoints);
                    iWK[0]++;
                }
            });
        }
    }

}