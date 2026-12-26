package com.example.dicerollerapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView diceImage;
    private Button rollButton;
    private Random random;

    private final int[] diceImages = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.diceImage);
        rollButton = findViewById(R.id.rollButton);
        random = new Random();

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        int number = random.nextInt(6);
        diceImage.setImageResource(diceImages[number]);
    }
}