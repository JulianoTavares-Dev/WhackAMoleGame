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

    private Mole[] moles = new Mole[9];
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
        moles[0] = new Mole((Button) findViewById(R.id.btnHole0));
        moles[1] = new Mole((Button) findViewById(R.id.btnHole1));
        moles[2] = new Mole((Button) findViewById(R.id.btnHole2));
        moles[3] = new Mole((Button) findViewById(R.id.btnHole3));
        moles[4] = new Mole((Button) findViewById(R.id.btnHole4));
        moles[5] = new Mole((Button) findViewById(R.id.btnHole5));
        moles[6] = new Mole((Button) findViewById(R.id.btnHole6));
        moles[7] = new Mole((Button) findViewById(R.id.btnHole7));
        moles[8] = new Mole((Button) findViewById(R.id.btnHole8));

        gameLogic = new GameLogic(moles, tvScore, tvTimer, this::onGameEnd);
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
        Leaderboard.addScore(this, new Player(playerName, finalScore));

        // Go to leaderboard screen
        Intent intent = new Intent(GameActivity.this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }
}