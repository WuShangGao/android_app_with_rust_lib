package com.example.myapplication;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FirstFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle saved) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_first, container, false);
    }

    // Helper method for the Activity to call
    public void updateText(String newText) {
        TextView tv = getView().findViewById(R.id.rust_message_text);
        if (tv != null) {
            tv.setText(newText);
        } else {
            // This will print to Logcat if it's still null
            android.util.Log.e("RUST_APP", "TextView is null! Check activity_main.xml ID.");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.d("FirstFragment", "onResume");
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.d("FirstFragment", "onStart");
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("FirstFragment", "onCreate");
    }
}
