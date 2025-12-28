package com.example.menuoptions;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button red;
    Button yellow;
    Button green;
    Button next;
    boolean isClicked = true;
    LinearLayout myBackground;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myBackground = findViewById(R.id.main);
        red = findViewById(R.id.button);
        yellow = findViewById(R.id.button2);
        green = findViewById(R.id.button3);
        next = findViewById(R.id.button5);

        red.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isClicked){
                    myBackground.setBackgroundColor(Color.RED);
                }
            }
        });
        yellow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isClicked){
                    myBackground.setBackgroundColor(Color.YELLOW);
                }
            }
        });
        green.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isClicked){
                    myBackground.setBackgroundColor(Color.GREEN);
                }
            }
        });
        next.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isClicked){
                    Intent i = new Intent(MainActivity.this, MainActivity2.class);
                    startActivity(i);

                }
            }
        });


    }
}