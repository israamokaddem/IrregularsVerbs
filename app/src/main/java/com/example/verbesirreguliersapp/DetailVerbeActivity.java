package com.example.verbesirreguliersapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailVerbeActivity extends AppCompatActivity {

    TextView txtInfinitif, txtPreterit, txtParticipe, txtFutur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_verbe);

        txtInfinitif = findViewById(R.id.txtInfinitif);
        txtPreterit = findViewById(R.id.txtPreterit);
        txtParticipe = findViewById(R.id.txtParticipe);
        txtFutur = findViewById(R.id.txtFutur);

        txtInfinitif.setText("Infinitif : " + getIntent().getStringExtra("infinitif"));
        txtPreterit.setText("Prétérit : " + getIntent().getStringExtra("preterit"));
        txtParticipe.setText("Participe passé : " + getIntent().getStringExtra("participe"));
        txtFutur.setText("Futur : " + getIntent().getStringExtra("futur"));
    }
}


