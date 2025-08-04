package com.example.arplacementapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Spinner drillSpinner = findViewById(R.id.drillSpinner);
        Button startARButton = findViewById(R.id.startARButton);

// Dummy drills
        String[] drills = {"Drill 1", "Drill 2", "Drill 3"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, drills);
        drillSpinner.setAdapter(adapter);

        startARButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ARActivity.class);
            startActivity(intent);
        });

    }
}