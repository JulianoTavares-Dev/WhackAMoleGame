package com.example.whackamolegame;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

public class GameLogic {

    // Fields
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private final TextView scoreText, timerText;
    private boolean isGameRunning;
    private Context context;

    /**
     * Constructor: takes context, a list of ImageView (the UML signature), scoreText and timerText.
     * Internally converts the ImageViews into Mole objects (UML: moles: ArrayList<Mole>)
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreTextView, TextView timerTextView) {
        this.context = context;
        this.scoreText = scoreTextView; // Consider renaming the field to scoreTextView
        this.timerText = timerTextView; // Consider renaming the field to timerTextView
        this.currentScore = 0;
        this.timeRemaining = (int) (GAME_DURATION / 1000L);
        this.currentMoleIndex = -1;
        this.random = new Random();
        this.isGameRunning = false;
        this.moleHandler = new Handler(Looper.getMainLooper());

        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            ImageView iv = moleViews.get(i);
            Mole mole = new Mole(i, iv);
            this.moles.add(mole);
        }

        updateScoreText(); // Keep this UI update
        if (timerText != null) {
            timerText.setText("Time: " + timeRemaining + "s");
        }
    }

    public void startGame() {
        currentScore = 0;
        isGameRunning = true;
        updateScoreText();

        // Setup game timer
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000L);
                timerText.setText("Time: " + timeRemaining + "s");
                // NOTE: do NOT spawn moles here; the moleHandler controls mole loop
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerText.setText("Time: 0s");
                stopGame();

                // Notify GameActivity that game ended
                if (context instanceof GameActivity) {
                    // CountDownTimer callbacks are on the main thread, but be defensive
                    ((GameActivity) context).onGameEnd();
                }
            }
        };

        // Setup mole runnable
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) return;
                spawnMole();
                // schedule next toggle after MOLE_DISPLAY_TIME
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };

        startTimer();
        startMoleLoop();
    }

    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.start();
        }
    }

    private void startMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            // start immediately (or after a small delay)
            moleHandler.post(moleRunnable);
        }
    }

    private void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    private void showMole(int index) {
        if (index >= 0 && index < moles.size()) {
            moles.get(index).setVisible(true);
            currentMoleIndex = index;
        }
    }

    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    private void updateScoreText() {
        if (scoreText != null) {
            scoreText.setText("Score: " + currentScore);
        }
    }

    private void spawnMole() {
        if (!isGameRunning || moles.isEmpty()) return;

        // hide old one first
        hideMole();

        // pick a new random index different from the previous
        int newIndex;
        if (moles.size() == 1) {
            newIndex = 0;
        } else {
            do {
                newIndex = random.nextInt(moles.size());
            } while (newIndex == currentMoleIndex);
        }

        showMole(newIndex);
    }

    /**
     * Called by GameActivity when user taps an ImageView/
     * The UI layer sends the index of the tapped hole.
     */
    public void onMoleWhacked(int moleIndex) {
        if (!isGameRunning) return;
        if (moleIndex < 0 || moleIndex >= moles.size()) return;

        Mole m = moles.get(moleIndex);
        if (m.isVisible() && moleIndex == currentMoleIndex) {
            currentScore++;
            updateScoreText();
            // hide the mole immediately so user can't re-whack
            m.setVisible(false);
            currentMoleIndex = -1;
        }
    }

    public int getCurrentScore() {
        return currentScore;
    }

    public void stopGame() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        stopMoleLoop();
        isGameRunning = false;
        hideMole();
    }
}
