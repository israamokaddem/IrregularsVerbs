// === fichier : AccueilActivity.java ===
package com.example.verbesirreguliersapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AccueilActivity extends AppCompatActivity {
    Button boutonCommencer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        boutonCommencer = findViewById(R.id.boutonCommencer);

        boutonCommencer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AccueilActivity.this, MenuPrincipalActivity.class);
                startActivity(intent);
            }
        });
    }
}
