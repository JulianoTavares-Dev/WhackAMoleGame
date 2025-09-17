package com.example.whackamolegame;

import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;

public class GameLogic {
    private final ImageView[] moleImages;
    private final TextView tvScore, tvTimer;
    private int score = 0;
    private int currentMoleIndex = -1;
    private final Random random = new Random();
    private final CountDownTimer timer;
    private final Runnable onGameEnd;
    private boolean isGameRunning = false;

    // Image resource IDs
    private final int HOLE_EMPTY = R.drawable.img_without_mole;
    private final int HOLE_WITH_MOLE = R.drawable.img_with_mole;

    public GameLogic(ImageView[] moleImages, TextView tvScore, TextView tvTimer, Runnable onGameEnd){
        this.moleImages = moleImages;
        this.tvScore = tvScore;
        this.tvTimer = tvTimer;
        this.onGameEnd = onGameEnd;

        // setup listeners
        for (ImageView moleImage : moleImages){
            moleImage.setImageResource(HOLE_EMPTY);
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
                isGameRunning = false;
                tvTimer.setText("Time: 0");
                onGameEnd.run();
            }
        };
    }

    public void startGame(){
        score = 0;
        isGameRunning = true;
        tvScore.setText("Score: 0");
        timer.start();
        spawnMole();
    }

    private void spawnMole() {
        if (!isGameRunning) return;

        hideCurrentMole();

        // pick random hole
        int newMoleIndex;
        do {
            newMoleIndex = random.nextInt(moleImages.length);
        } while (newMoleIndex == currentMoleIndex);

        currentMoleIndex = newMoleIndex;
        moleImages[currentMoleIndex].setImageResource(HOLE_WITH_MOLE);
    }

    private void hideCurrentMole(){
        // clear old mole
        if (currentMoleIndex != -1) {
            moleImages[currentMoleIndex].setImageResource(HOLE_EMPTY);
        }
    }

    public void onMoleWhacked(int moleIndex){
        if (!isGameRunning) return;

        if (moleIndex == currentMoleIndex){
            score++;
            tvScore.setText("Score: " + score);

            hideCurrentMole();
            currentMoleIndex = -1;

            spawnMole();
        }
    }

    public int getScore() {
        return score;
    }

    public void stopGame(){
        if (timer != null){
            timer.cancel();
        }
        isGameRunning = false;
        hideCurrentMole();
    }
}
