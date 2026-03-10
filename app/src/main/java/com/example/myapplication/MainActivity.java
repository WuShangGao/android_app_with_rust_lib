package com.example.myapplication;

import android.os.Bundle;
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
    }
}

