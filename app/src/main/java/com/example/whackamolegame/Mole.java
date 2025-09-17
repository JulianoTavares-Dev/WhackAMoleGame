package com.example.whackamolegame;

import android.widget.Button;

public class Mole {
    private final Button button;
    private boolean isVisible;

    public Mole(Button button){
        this.button = button;
        this.isVisible = false;
        reset();
    }

    //show mole
    public void appear(){
        isVisible = true;
        button.setText("Mole!");
    }

    //hide mole
    public void hide(){
        isVisible = false;
        button.setText("Hole");
    }

    //when tapped, check if it hit was valid
    public boolean whack(){
        if (isVisible) {
            hide();
            return true;
        }
        return false;
    }

    public void reset(){
        hide();
    }

    public Button getButton(){
        return button;
    }
}
