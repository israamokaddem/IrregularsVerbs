package com.example.verbesirreguliersapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AfficherTraductionActivity extends AppCompatActivity {

    TextView txtVerbeTraduit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afficher_traduction);

        txtVerbeTraduit = findViewById(R.id.txtVerbeTraduit);

        String verbe = getIntent().getStringExtra("verbe");
        String traduction = getIntent().getStringExtra("traduction");

        txtVerbeTraduit.setText(verbe + " → " + traduction);
    }
}

