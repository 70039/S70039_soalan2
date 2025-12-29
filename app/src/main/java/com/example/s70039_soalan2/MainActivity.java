package com.example.s70039_soalan2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends  AppCompatActivity{
    private int counter = 0;
    private TextView tvCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCounter = findViewById(R.id.tvCounter);

        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt("COUNTER_KEY") + 1;
        } else {
            counter = 0;
        }

        @Override
                protected void onSaveInstanceState(android.os.Bundle outState){
            super.onSaveInstanceState(outState);
            outState.putInt("COUNTER_KEY", counter);
        }
    }
}

