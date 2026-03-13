package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    static {
        // If your lib is "libmy_rust_lib.so", use "my_rust_lib"
        System.loadLibrary("my_rust_lib");
    }

    // Must match the name after "Java_package_name_MainActivity_" in your Rust code
    public native String helloFromRust();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Contains the FragmentContainerView

        Button btn = findViewById(R.id.btn_call_rust);
        btn.setOnClickListener(v -> {
            // 1. Get data from Rust
            String result = helloFromRust();

            // 2. Find the Fragment currently in the container
            FirstFragment fragment = (FirstFragment) getSupportFragmentManager()
                    .findFragmentById(R.id.fragment_container);

            // 3. Update the Fragment's UI
            if (fragment != null) {
                fragment.updateText(result);
            }
        });

        btn = findViewById(R.id.btn_call_my_game);
        btn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MyGameActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("MainActivity", "onResume");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("MainActivity", "onStart");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("MainActivity", "onRestart");
    }

}

