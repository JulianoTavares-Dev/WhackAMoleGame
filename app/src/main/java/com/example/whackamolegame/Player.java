package com.example.whackamolegame;

import android.graphics.drawable.Drawable;

/**
 * Player class
 * Takes care of player actions like name, avatar, score
 */
public class Player {

    // Fields
    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    /**
     * Constructor
     * @param name Player Name
     * @param avatar Player avatar (mole)
     * @param score Player score
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    // Getter methods for name, avatar and score
    public String getPlayerName() {
        return playerName;
    }
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }
    public int getPlayerScore() {
        return playerScore;
    }
}