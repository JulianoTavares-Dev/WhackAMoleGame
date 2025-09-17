package com.example.whackamolegame;

import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class GameLogic {
    private final Mole[] moles;
    private final TextView tvScore, tvTimer;
    private int score = 0;
    private int currentMoleIndex = -1;
    private final Random random = new Random();
    private final CountDownTimer timer;

    public GameLogic(Mole[] moles, TextView tvScore, TextView tvTimer, Runnable onGameEnd){
        this.moles = moles;
        this.tvScore = tvScore;
        this.tvTimer = tvTimer;

        // setup listeners
        for (int i = 0 ; i < moles.length; i++){
            int index = i;
            moles[i].getButton().setOnClickListener(v -> {
                if(moles[index].whack()){
                    score++;
                    tvScore.setText("Score: " + score);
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
            moles[currentMoleIndex].hide();
        }
        // pick random hole
        currentMoleIndex = random.nextInt(moles.length);
        moles[currentMoleIndex].appear();
    }

    public int getScore() {
        return score;
    }
}
