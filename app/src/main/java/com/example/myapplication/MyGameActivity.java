package com.example.myapplication;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import com.google.android.material.snackbar.Snackbar;
import com.google.androidgamesdk.GameActivity;

public class MyGameActivity extends GameActivity {

    static {
        // If your lib is "libmy_rust_lib.so", use "my_rust_lib"
        System.loadLibrary("my_rust_lib");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = findViewById(android.R.id.content);

        // Inflate your overlay layout
        View overlay = getLayoutInflater().inflate(R.layout.activity_my_game, root, false);

        // Add overlay on top of GameActivity's SurfaceView
        root.addView(overlay);
        overlay.bringToFront();

        // Handle the buttons in the overlay
        Button select = overlay.findViewById(R.id.btn_select);
        select.setOnClickListener(v -> {
            Snackbar.make(overlay, "Select pressed!", Snackbar.LENGTH_SHORT).show();
        });

        Button pan = overlay.findViewById(R.id.btn_pan);
        pan.setOnClickListener(v -> {
            Snackbar.make(overlay, "Pan pressed!", Snackbar.LENGTH_SHORT).show();
        });

        Button back = overlay.findViewById(R.id.btn_back);
        back.setOnClickListener(v -> {
            finish();
        });
    }
}