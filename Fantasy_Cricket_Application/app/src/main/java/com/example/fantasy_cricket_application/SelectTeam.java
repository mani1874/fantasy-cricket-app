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
import android.widget.Toast;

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
import java.util.HashMap;
import java.util.Map;

//this class allows the user to select a gameweek team. I.e. make captaincy and chip choices.
public class SelectTeam extends AppCompatActivity {

    private Button tripleCaptain;
    private Button doublePoints;
    private Button confirmButton;
    private Button resetButton;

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

    private String emailID;
    FirebaseFirestore db;
    FirebaseStorage storage;
    StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_team);
        this.setTitle("Select Team"); //set title name
        //need to initialise the variables above
        tripleCaptain = findViewById(R.id.tripleCaptainBtn);
        doublePoints = findViewById(R.id.doubleGWPointsBtn);
        confirmButton = findViewById(R.id.confirmSelection);
        resetButton = findViewById(R.id.resetBtn);

        selBatsmen1 = findViewById(R.id.selectBat1);
        selBatsmen2 = findViewById(R.id.selectBat2);
        selBatsmen3 = findViewById(R.id.selectBat3);
        selBatsmen4 = findViewById(R.id.selectBat4);

        selBowler1 = findViewById(R.id.selectBowl1);
        selBowler2 = findViewById(R.id.selectBowl2);
        selBowler3 = findViewById(R.id.selectBowl3);

        selWK = findViewById(R.id.selectWK);
        selAR1 = findViewById(R.id.selectAR1);
        selAR2 = findViewById(R.id.selectAR2);
        selAR3 = findViewById(R.id.selectAR3);

        txtBat1 = findViewById(R.id.txtSelBatsmen1);
        txtBat2 = findViewById(R.id.txtSelBatsmen2);
        txtBat3 = findViewById(R.id.txtSelBatsmen3);
        txtBat4 = findViewById(R.id.txtSelBatsmen4);

        txtBowl1 = findViewById(R.id.txtSelBowl1);
        txtBowl2 = findViewById(R.id.txtSelBowl2);
        txtBowl3 = findViewById(R.id.txtSelBowl3);

        txtWK = findViewById(R.id.txtSelWK);
        txtAR1 = findViewById(R.id.txtSelAR1);
        txtAR2 = findViewById(R.id.txtSelAR2);
        txtAR3 = findViewById(R.id.txtSelAR3);

        txtCapName = findViewById(R.id.txtCaptainName);
        emailID = LoginActivity.getEmail();
        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
        //need to grab the data of the team from the database
        setDoublePointsData();
        setTripleCaptainData();
        setCaptainData();
        setBatsmenData();
        setBowlerData();
        setWKandARData();

        //they can confirm their selections which are validated
        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (txtCapName.getText().equals("")){
                    Toast.makeText(SelectTeam.this, "Please select a player to be captain!", Toast.LENGTH_SHORT).show();
                }
                else{
                    db.collection("teams").document(emailID).update("captainName",txtCapName.getText().toString().replaceAll(" ","_"));
                    startActivity(new Intent(SelectTeam.this, HomeActivity.class));
                    finish();
                }
            }
        });

        //they can reset their selection choices
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetTripleCaptainData();
                resetDoublePointsData();
                setCaptainData();
            }
        });

        //they can play a double points chip
        doublePoints.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        int x;
                        DocumentSnapshot ds = task.getResult();
                        //validation
                        if ((ds.getString("doublePointsPlayed").equals("2"))){
                            Toast.makeText(SelectTeam.this, "Sorry you have already played 2 double game week points chips", Toast.LENGTH_SHORT).show();
                        }
                        else{
                            //checking the triple captain chip isn't already in play
                            if (tripleCaptain.isEnabled()){
                                if (ds.getString("doublePointsPlayed") != null) {
                                    x = Integer.parseInt(ds.getString("doublePointsPlayed")) + 1;
                                    Map<String,Object> dp = new HashMap<>();
                                    dp.put("doublePoints", "true");
                                    dp.put("doublePointsPlayed", Integer.toString(x));
                                    db.collection("teams").document(emailID).update(dp);
                                    doublePoints.setEnabled(false);
                                }
                            }
                            else{
                                Toast.makeText(SelectTeam.this, "Triple captain chip already in play!", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });
            }
        });

        //they can play a triple captain chip
        tripleCaptain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        int x;
                        DocumentSnapshot ds = task.getResult();
                        //validation
                        if ((ds.getString("tripleCaptainPlayed").equals("2"))){
                            Toast.makeText(SelectTeam.this, "Sorry you have already played 2 triple captain chips", Toast.LENGTH_SHORT).show();
                        }
                        else{
                            //checking the double points chip isn't already in play
                            if (doublePoints.isEnabled()){
                                if (ds.getString("tripleCaptainPlayed") != null) {
                                    x = Integer.parseInt(ds.getString("tripleCaptainPlayed")) + 1;
                                    Map<String,Object> tc = new HashMap<>();
                                    tc.put("tripleCaptain", "true");
                                    tc.put("tripleCaptainPlayed", Integer.toString(x));
                                    db.collection("teams").document(emailID).update(tc);
                                    tripleCaptain.setEnabled(false);
                                }
                            }
                            else{
                                Toast.makeText(SelectTeam.this, "Double GW Points chip already in play!", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });
            }
        });

        //selecting a batsmen
        selBatsmen1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBat1.getText().toString());
            }
        });

        selBatsmen2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBat2.getText().toString());
            }
        });

        selBatsmen3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBat3.getText().toString());
            }
        });

        selBatsmen4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBat4.getText().toString());
            }
        });

        selBowler1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBowl1.getText().toString());
            }
        });

        selBowler2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBowl2.getText().toString());
            }
        });

        selBowler3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtBowl3.getText().toString());
            }
        });

        selWK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtWK.getText().toString());
            }
        });

        selAR1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtAR1.getText().toString());
            }
        });

        selAR2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtAR2.getText().toString());
            }
        });

        selAR3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCapName.setText(txtAR3.getText().toString());
            }
        });

    }

    private void resetTripleCaptainData(){
        if (!(tripleCaptain.isEnabled())){
            db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    int x;
                    DocumentSnapshot ds = task.getResult();
                    x = Integer.parseInt(ds.getString("tripleCaptainPlayed")) - 1;
                    Map<String,Object> tc = new HashMap<>();
                    tc.put("tripleCaptain", "false");
                    tc.put("tripleCaptainPlayed", Integer.toString(x));
                    db.collection("teams").document(emailID).update(tc);
                    tripleCaptain.setEnabled(true);
                }
            });
        }
    }

    private void resetDoublePointsData(){
        if (!(doublePoints.isEnabled())){
            db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                @Override
                public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                    int x;
                    DocumentSnapshot ds = task.getResult();
                    x = Integer.parseInt(ds.getString("doublePointsPlayed")) - 1;
                    Map<String,Object> dp = new HashMap<>();
                    dp.put("doublePoints", "false");
                    dp.put("doublePointsPlayed", Integer.toString(x));
                    db.collection("teams").document(emailID).update(dp);
                    doublePoints.setEnabled(true);
                }
            });
        }
    }

    private void setDoublePointsData(){
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                if ((ds.getString("doublePoints") != null)){
                    if ((ds.getString("doublePoints").equals("true"))){
                        doublePoints.setEnabled(false);
                    }
                    else{
                        doublePoints.setEnabled(true);
                    }
                }
            }
        });
    }

    private void setTripleCaptainData(){
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                if ((ds.getString("tripleCaptain") != null)){
                    if ((ds.getString("tripleCaptain").equals("true"))){
                        tripleCaptain.setEnabled(false);
                    }
                    else{
                        tripleCaptain.setEnabled(true);
                    }
                }
            }
        });
    }

    private void setCaptainData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();
                if ((ds.getString("captainName").equals("select"))){
                    txtCapName.setText("");
                }
                else{
                    String capName = ds.getString("captainName");
                    txtCapName.setText(capName.replaceAll("_"," "));
                }
            }
        });
    }

    private void setWKandARData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("wicketKeeper")) != null){
                    String wk = ds.getString("wicketKeeper");
                    txtWK.setText(wk.replaceAll("_"," "));
                    String location = "playersWKImages/" + wk + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selWK.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("allRounder1")) != null){
                    String ar1 = ds.getString("allRounder1");
                    txtAR1.setText(ar1.replaceAll("_"," "));
                    String location = "playersARImages/" + ar1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selAR1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("allRounder2")) != null){
                    String ar2 = ds.getString("allRounder2");
                    txtAR2.setText(ar2.replaceAll("_"," "));
                    String location = "playersARImages/" + ar2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selAR2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("allRounder3")) != null){
                    String ar3 = ds.getString("allRounder3");
                    txtAR3.setText(ar3.replaceAll("_"," "));
                    String location = "playersARImages/" + ar3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selAR3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    private void setBowlerData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("bowler1")) != null){
                    String bowl1 = ds.getString("bowler1");
                    txtBowl1.setText(bowl1.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowl1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBowler1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("bowler2")) != null){
                    String bowl2 = ds.getString("bowler2");
                    txtBowl2.setText(bowl2.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowl2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBowler2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("bowler3")) != null){
                    String bowl3 = ds.getString("bowler3");
                    txtBowl3.setText(bowl3.replaceAll("_"," "));
                    String location = "playersBowlersImages/" + bowl3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBowler3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    private void setBatsmenData() {
        db.collection("teams").document(emailID).get().addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
            @Override
            public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                DocumentSnapshot ds = task.getResult();

                if ((ds.getString("batsmen1")) != null){
                    String bat1 = ds.getString("batsmen1");
                    txtBat1.setText(bat1.replaceAll("_"," "));
                    String location = "playersImages/" + bat1 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBatsmen1.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen2")) != null){
                    String bat2 = ds.getString("batsmen2");
                    txtBat2.setText(bat2.replaceAll("_"," "));
                    String location = "playersImages/" + bat2 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBatsmen2.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen3")) != null){
                    String bat3 = ds.getString("batsmen3");
                    txtBat3.setText(bat3.replaceAll("_"," "));
                    String location = "playersImages/" + bat3 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBatsmen3.setImageBitmap(bitmap);
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if ((ds.getString("batsmen4")) != null){
                    String bat4 = ds.getString("batsmen4");
                    txtBat4.setText(bat4.replaceAll("_"," "));
                    String location = "playersImages/" + bat4 + ".jpg";
                    storageReference = storage.getReference(location);
                    try {
                        File localFile = File.createTempFile("tempfile",".jpg");
                        storageReference.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                selBatsmen4.setImageBitmap(bitmap);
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