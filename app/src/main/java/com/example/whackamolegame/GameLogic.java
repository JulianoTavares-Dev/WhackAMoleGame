package com.example.whackamolegame;

import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class GameLogic {
    private final Button[] holes;
    private final TextView tvScore, tvTimer;
    private int score = 0;
    private int currentMoleIndex = -1;
    private final Random random = new Random();
    private final CountDownTimer timer;

    public GameLogic(Button[] holes, TextView tvScore, TextView tvTimer, Runnable onGameEnd){
        this.holes = holes;
        this.tvScore = tvScore;
        this.tvTimer = tvTimer;

        // setup click listeners
        for (int i = 0 ; i < holes.length; i++){
            int index = i;
            holes[i].setOnClickListener(v -> {
                if(index == currentMoleIndex){
                    score++;
                    tvScore.setText("Score: " + score);
                    holes[index].setText("Holes");
                    currentMoleIndex = -1;
                }
            });
        }

        // 30 second timer
        timer = new CountDownTimer(30000, 1000){
            @Override
            public void onTick(long millisUntilFinished){
                tvTimer.setText("Time: " + millisUntilFinished / 1000);
                spawnMole();
            }

            @Override
            public void onFinish(){
                tvTimer.setText("Game Over!");
                onGameEnd.run();
            }
        };
    }

    public void startGame(){
        score = 0;
        tvScore.setText("Score: 0");
        timer.start();
    }

    private void spawnMole() {
        // clear old mole
        if (currentMoleIndex != -1) {
            holes[currentMoleIndex].setText("Hole");
        }
        // pick random hole
        currentMoleIndex = random.nextInt(holes.length);
        holes[currentMoleIndex].setText("Mole!");
    }

    public int getScore() {
        return score;
    }
}
