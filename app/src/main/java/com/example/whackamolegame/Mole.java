package com.example.whackamolegame;

import android.widget.ImageView;

public class Mole {
    // Fields
    private int index;
    private ImageView imageView;
    private boolean isVisible;

    // Constructor
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
        // ensure the ImageView starts with the "no mole" drawable (safe default)
        try {
            imageView.setImageResource(R.drawable.img_without_mole);
        } catch (Exception e) {
            // ignore if resource missing; app shouldn't crash here
        }
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Set visibility of this mole - this updates the ImageView resource and the internal flag.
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
