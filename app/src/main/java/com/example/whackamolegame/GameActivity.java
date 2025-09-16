package com.example.whackamolegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import android.content.Intent;

public class GameActivity extends AppCompatActivity {

    private Button[] holes = new Button[9];
    private TextView tvScore, tvTimer;
    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        String playerName = getIntent().getStringExtra(PlayerActivity.EXTRA_PLAYER_NAME);
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        if (playerName != null) tvWelcome.setText("Player: " + playerName);

        tvScore = findViewById(R.id.tvScore);
        tvTimer = findViewById(R.id.tvTimer);

        // connect the 9 buttons
        holes[0] = findViewById(R.id.btnHole0);
        holes[1] = findViewById(R.id.btnHole1);
        holes[2] = findViewById(R.id.btnHole2);
        holes[3] = findViewById(R.id.btnHole3);
        holes[4] = findViewById(R.id.btnHole4);
        holes[5] = findViewById(R.id.btnHole5);
        holes[6] = findViewById(R.id.btnHole6);
        holes[7] = findViewById(R.id.btnHole7);
        holes[8] = findViewById(R.id.btnHole8);

        gameLogic = new GameLogic(holes, tvScore, tvTimer, this::onGameEnd);
        gameLogic.startGame();


        /*
        // temporary : set click listeners (testing purpose)
        for (int i = 0; i < holes.length; i++){
            int index = i;
            holes[i].setOnClickListener(v -> {
                holes[index].setText("Hit!");
            });
        }


        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

         */
    }

    private void onGameEnd(){
        String playerName = getIntent().getStringExtra(PlayerActivity.EXTRA_PLAYER_NAME);
        int finalScore = gameLogic.getScore();

        // Save to leaderboard
        Leaderboard.addScore(new Player(playerName, finalScore));

        // Go to leaderboard screen
        Intent intent = new Intent(GameActivity.this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }
}