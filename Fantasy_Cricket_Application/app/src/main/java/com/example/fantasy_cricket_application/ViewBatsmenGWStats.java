package com.example.fantasy_cricket_application;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;

//this class allows the users to view gameweek stats of batsmen
public class ViewBatsmenGWStats extends AppCompatActivity {

    private ListView batsmenGWStatsLV;
    FirebaseFirestore db;
    ArrayList<BatsmenGW> players = new ArrayList<>();
    private ArrayAdapter<BatsmenGW> adapter;
    private Button backBtn;
    ArrayList<String> collection = new ArrayList<String>(Arrays.asList("playersGW1","playersGW2","playersGW3"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_batsmen_gwstats);
        this.setTitle("View Batsmen GW stats");

        batsmenGWStatsLV = findViewById(R.id.batsmengwLV);
        db = FirebaseFirestore.getInstance();
        adapter = new ViewBatsmenGWStats.PlayerAdapter(this, new ArrayList<BatsmenGW>());
        backBtn = findViewById(R.id.batsmengwBackBtn);

        db.collection(collection.get(Integer.parseInt(HomeActivity.gwNo)-1)).get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    BatsmenGW p = qdoc.toObject(ViewBatsmenGWStats.BatsmenGW.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        batsmenGWStatsLV.setAdapter(adapter);

        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewBatsmenGWStats.this, PlayerStats.class));
                finish();
            }
        });

    }

    class PlayerAdapter extends ArrayAdapter<BatsmenGW>{
        ArrayList<BatsmenGW> players;
        PlayerAdapter(Context context,ArrayList<BatsmenGW> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.batsmenstats_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.bNameTV);
            TextView playerRuns = convertView.findViewById(R.id.bRunsTV);
            TextView playerSixes = convertView.findViewById(R.id.bSixesTV);
            TextView playerFours = convertView.findViewById(R.id.bFoursTV);
            TextView playerTwos = convertView.findViewById(R.id.bTwosTV);

            BatsmenGW p = players.get(position);
            playerName.setText(p.getName());
            playerRuns.setText(p.getRuns());
            playerSixes.setText(p.getSixes());
            playerFours.setText(p.getFours());
            playerTwos.setText(p.getTwos());

            return convertView;
        }

    }

    public static class BatsmenGW{

        private String name;
        private String runs;
        private String sixes;
        private String fours;
        private String twos;

        public BatsmenGW(){
        }

        public BatsmenGW(String name, String runs, String sixes, String fours, String twos){
            this.name = name;
            this.runs = runs;
            this.sixes = sixes;
            this.fours = fours;
            this.twos = twos;
        }

        public String getName() {
            return name;
        }

        public String getRuns() {
            return runs;
        }

        public String getSixes() {
            return sixes;
        }

        public String getFours() {
            return fours;
        }

        public String getTwos() {
            return twos;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setRuns(String runs) {
            this.runs = runs;
        }

        public void setSixes(String sixes) {
            this.sixes = sixes;
        }

        public void setFours(String fours) {
            this.fours = fours;
        }

        public void setTwos(String twos) {
            this.twos = twos;
        }

        @Override
        public String toString() {
            return this.name + " " + this.runs + " " + this.sixes + " " + this.fours + " " + this.twos;
        }
    }
}
