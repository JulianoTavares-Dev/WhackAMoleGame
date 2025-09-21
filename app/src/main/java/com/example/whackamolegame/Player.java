package com.example.whackamolegame;

import android.graphics.drawable.Drawable;

public class Player {
    // Fields from UML
    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    // Constructor from UML
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    // Getters from UML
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