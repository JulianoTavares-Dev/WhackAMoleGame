package com.example.whackamolegame;

import android.widget.ImageView;

/**
 * Mole - Model class representing single mole in game
 * Manages visual state and behaviour of each individual mole hole
 */
public class Mole {

    // Fields
    private int index;
    private ImageView imageView;
    private boolean isVisible;

    /**
     * Constructor
     * @param index The unique identifier for this mole
     * @param imageView The imageView that will display the mole's visual state
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;

        // Ensure the ImageView starts with the "no mole" drawable
        try {
            imageView.setImageResource(R.drawable.img_without_mole);
        } catch (Exception e) {
            // ignore if resource missing; app shouldn't crash here
        }
    }

    /**
     * Returns the unique index of this mole
     * @return mole index
     */
    public int getIndex() {
        return index;
    }

    /**
     * Returns ImageView associated with mole
     * @return ImageView that displays mole
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Returns current visibility state of mole
     * @return if mole is visible
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Set visibility of this mole - this updates the ImageView resource and the internal flag
     * When visible = true -> use img_with_mole
     * When visible = false -> use img_without_mole
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
        if (imageView != null) {
            if (visible) {
                imageView.setImageResource(R.drawable.img_with_mole);
            } else {
                imageView.setImageResource(R.drawable.img_without_mole);
            }
        }
    }
}
