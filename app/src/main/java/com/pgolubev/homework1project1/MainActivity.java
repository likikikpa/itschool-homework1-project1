package com.pgolubev.homework1project1;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private SeekBar seekRed, seekGreen, seekBlue;
    private TextView textRedValue, textGreenValue, textBlueValue;
    private Button buttonApply;

    private int r = 0, g = 0, b = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        seekRed = findViewById(R.id.seekRed);
        seekGreen = findViewById(R.id.seekGreen);
        seekBlue = findViewById(R.id.seekBlue);

        textRedValue = findViewById(R.id.textRedValue);
        textGreenValue = findViewById(R.id.textGreenValue);
        textBlueValue = findViewById(R.id.textBlueValue);

        buttonApply = findViewById(R.id.buttonApply);

        setupSeekBar(seekRed, textRedValue, "R");
        setupSeekBar(seekGreen, textGreenValue, "G");
        setupSeekBar(seekBlue, textBlueValue, "B");

        buttonApply.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ColorActivity.class);
            intent.putExtra("R", r);
            intent.putExtra("G", g);
            intent.putExtra("B", b);
            startActivity(intent);
        });
    }

    private void setupSeekBar(SeekBar seekBar, TextView valueView, String channel) {
        seekBar.setMax(255);
        valueView.setText("0");

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                valueView.setText(String.valueOf(progress));
                switch (channel) {
                    case "R":
                        r = progress;
                        break;
                    case "G":
                        g = progress;
                        break;
                    case "B":
                        b = progress;
                        break;
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar sb) {}

            @Override
            public void onStopTrackingTouch(SeekBar sb) {}
        });
    }
}
