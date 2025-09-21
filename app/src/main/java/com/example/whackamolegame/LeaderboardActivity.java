package com.example.whackamolegame;

import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        // Get the leaderboard instance - NOW WITHOUT A CONTEXT PARAMETER
        Leaderboard leaderboard = Leaderboard.getInstance();
        ArrayList<Player> players = leaderboard.getLeaderboard();

        ListView listView = findViewById(R.id.listViewLeaderboard);
        LeaderboardAdapter adapter = new LeaderboardAdapter(this, players);
        listView.setAdapter(adapter);
    }
}
