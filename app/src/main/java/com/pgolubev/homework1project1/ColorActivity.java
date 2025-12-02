package com.pgolubev.homework1project1;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.LinearLayout;

public class ColorActivity extends AppCompatActivity {

    private LinearLayout rootLayout;
    private TextView textRgb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_color);

        rootLayout = findViewById(R.id.rootLayout);
        textRgb = findViewById(R.id.textRgb);

        int r = getIntent().getIntExtra("R", 0);
        int g = getIntent().getIntExtra("G", 0);
        int b = getIntent().getIntExtra("B", 0);

        int color = Color.rgb(r, g, b);
        rootLayout.setBackgroundColor(color);
        String rgbText = "RGB(" + r + ", " + g + ", " + b + ")";
        textRgb.setText(rgbText);
    }
}