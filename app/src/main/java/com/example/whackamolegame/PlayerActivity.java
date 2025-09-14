package com.example.whackamolegame;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class PlayerActivity extends AppCompatActivity {

    public static final String EXTRA_PLAYER_NAME = "PLAYER_NAME";
    private EditText etPlayerName;
    private Button btnPlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        etPlayerName = findViewById(R.id.etPlayerName);
        btnPlay = findViewById(R.id.btnPlay);

        btnPlay.setOnClickListener(v -> {
            String name = etPlayerName.getText().toString().trim();
            if(name.isEmpty()){
                Toast.makeText(this, "Please enter your name" , Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(PlayerActivity.this, GameActivity.class);
            i.putExtra(EXTRA_PLAYER_NAME, name);
            startActivity(i);
        });

        /*

        EdgeToEdge.enable(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

         */
    }
}