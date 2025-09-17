package com.example.whackamolegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        //Find ListView from XML Layout
        ListView listView = findViewById(R.id.leaderboard_listview);

        //Get the leaderboard data
        List<Player> playerList = Leaderboard.getScores(this);
        ArrayList<Player> players = new ArrayList<>(playerList);

        //Create adapter
        LeaderboardAdapter adapter = new LeaderboardAdapter(this, players);

        //Connect the adapter to the listview
        listView.setAdapter(adapter);

    }
}