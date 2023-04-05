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

import org.w3c.dom.Text;

import java.util.ArrayList;
import java.util.Arrays;

//this class allows the users to view gameweek stats of wicketkeepers
public class ViewWKGWStats extends AppCompatActivity {

    private ListView wkGWStatsLV;
    private Button wkGWStatsBack;
    FirebaseFirestore db;
    ArrayList<WicketKeeperGW> players = new ArrayList<>();
    ArrayAdapter<WicketKeeperGW> adapter;
    ArrayList<String> collection = new ArrayList<String>(Arrays.asList("playersWKsGW1","playersWKsGW2","playersWKsGW3"));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_wkgwstats);
        this.setTitle("View WK GW stats");

        wkGWStatsLV = findViewById(R.id.wkGWStatsLV);
        wkGWStatsBack = findViewById(R.id.wkGWStatsBackBtn);
        db = FirebaseFirestore.getInstance();
        adapter = new ViewWKGWStats.PlayerAdapter(this, new ArrayList<WicketKeeperGW>());

        db.collection(collection.get(Integer.parseInt(HomeActivity.gwNo)-1)).get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
            @Override
            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                for (QueryDocumentSnapshot qdoc : queryDocumentSnapshots){
                    WicketKeeperGW p = qdoc.toObject(ViewWKGWStats.WicketKeeperGW.class);
                    players.add(p);
                }
                adapter.addAll(players);
            }
        });

        wkGWStatsLV.setAdapter(adapter);

        wkGWStatsBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(ViewWKGWStats.this, PlayerStats.class));
                finish();
            }
        });

    }

    class PlayerAdapter extends ArrayAdapter<WicketKeeperGW>{
        ArrayList<WicketKeeperGW> players;
        PlayerAdapter(Context context, ArrayList<WicketKeeperGW> players){
            super(context, 0, players);
            this.players = players;
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
            if (convertView == null){
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.wkstats_list_item, parent, false);
            }

            TextView playerName = convertView.findViewById(R.id.wkstatsNameTV);
            TextView playerCatches = convertView.findViewById(R.id.wkstatsCatchesTV);
            TextView playerPlayed = convertView.findViewById(R.id.wkstatsPlayedTV);
            TextView playerRunOuts = convertView.findViewById(R.id.wkstatsROutsTV);
            TextView playerStumpings = convertView.findViewById(R.id.wkstatsStumpingsTV);

            WicketKeeperGW p = players.get(position);
            playerName.setText(p.getName());
            playerCatches.setText(p.getCatches());
            playerPlayed.setText(p.getPlayed());
            playerRunOuts.setText(p.getRunOuts());
            playerStumpings.setText(p.getStumpings());

            return convertView;
        }

    }

    public static class WicketKeeperGW{

        private String name;
        private String catches;
        private String played;
        private String runOuts;
        private String stumpings;

        public WicketKeeperGW(){
        }

        public WicketKeeperGW(String name, String catches, String played, String runOuts, String stumpings){
            this.name = name;
            this.catches = catches;
            this.played = played;
            this.runOuts = runOuts;
            this.stumpings = stumpings;
        }

        public String getName() {
            return name;
        }

        public String getCatches() {
            return catches;
        }

        public String getPlayed() {
            return played;
        }

        public String getRunOuts() {
            return runOuts;
        }

        public String getStumpings() {
            return stumpings;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setCatches(String catches) {
            this.catches = catches;
        }

        public void setPlayed(String played) {
            this.played = played;
        }

        public void setRunOuts(String runOuts) {
            this.runOuts = runOuts;
        }

        public void setStumpings(String stumpings) {
            this.stumpings = stumpings;
        }

        @Override
        public String toString() {
            return this.name + " " + this.catches + " " + this.played + " " + this.runOuts + " " + this.stumpings;
        }
    }

}