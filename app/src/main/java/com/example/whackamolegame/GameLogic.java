package com.example.whackamolegame;

import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * GameLogic - Core game engine
 * Handles game time, mole appearing, score and game state
 */
public class GameLogic {

    // CONSTANTS
    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    // Game State fields
    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    // Game components
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;

    // UI References
    private final TextView scoreText, timerText;
    private boolean isGameRunning;
    private Context context;

    /**
     * Constructor: takes context, a list of ImageView, scoreText and timerText
     * Internally converts the ImageViews into Mole objects
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews, TextView scoreTextView, TextView timerTextView) {
        this.context = context;
        this.scoreText = scoreTextView;
        this.timerText = timerTextView;

        //Initialise game state
        this.currentScore = 0;
        this.timeRemaining = (int) (GAME_DURATION / 1000L);
        this.currentMoleIndex = -1;

        this.random = new Random();
        this.isGameRunning = false;
        this.moleHandler = new Handler(Looper.getMainLooper());

        // Creates Mole objects from ImageViews
        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            ImageView iv = moleViews.get(i);
            Mole mole = new Mole(i, iv);
            this.moles.add(mole);
        }

        // Initialise UI Displays
        updateScoreText();
        if (timerText != null) {
            timerText.setText("Time: " + timeRemaining + "s");
        }
    }

    /**
     * Starts the game
     * Initialises timers and begins mole appearance loop
     */
    public void startGame() {
        currentScore = 0;
        isGameRunning = true;
        updateScoreText();

        // Setup game timer for overall game duration
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000L);
                timerText.setText("Time: " + timeRemaining + "s");
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                timerText.setText("Time: 0s");
                stopGame();

                // Notify GameActivity that game ended
                if (context instanceof GameActivity) {
                    ((GameActivity) context).onGameEnd();
                }
            }
        };

        // Setup mole appearance runnable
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

    /**
     * Starts game timer
     */
    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.start();
        }
    }

    /**
     * Starts mole appearance loop
     */
    private void startMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            // start immediately
            moleHandler.post(moleRunnable);
        }
    }

    /**
     * Stops mole appearance loop
     */
    private void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /**
     * Makes a mole visible at the specified index
     * @param index The index of the mole to show
     */
    private void showMole(int index) {
        if (index >= 0 && index < moles.size()) {
            moles.get(index).setVisible(true);
            currentMoleIndex = index;
        }
    }

    /**
     * Hides currently visible mole
     */
    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
            currentMoleIndex = -1;
        }
    }

    /**
     * Updates score display
     */
    private void updateScoreText() {
        if (scoreText != null) {
            scoreText.setText("Score: " + currentScore);
        }
    }

    /**
     * Spawns a new mole at a random location
     */
    private void spawnMole() {
        if (!isGameRunning || moles.isEmpty()) return;

        // hide old one first
        hideMole();

        // pick a new random index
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
     * Called by GameActivity when user taps an ImageView
     * The UI layer sends the index of the tapped hole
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

    /**
     * @return The current player score
     */
    public int getCurrentScore() {
        return currentScore;
    }

    /**
     * Stops game and cleans up resources
     */
    public void stopGame() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        stopMoleLoop();
        isGameRunning = false;
        hideMole();
    }
}
