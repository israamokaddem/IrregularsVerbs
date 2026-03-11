package com.example.verbesirreguliersapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuPrincipalActivity extends AppCompatActivity {

    Button btnTousLesVerbes, btnQuiz, btnTraduction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_principal);

        btnTousLesVerbes = findViewById(R.id.btnTousLesVerbes);
        btnQuiz = findViewById(R.id.btnQuiz);
        btnTraduction = findViewById(R.id.btnTraduction);

        btnTousLesVerbes.setOnClickListener(v -> {
            Intent intent = new Intent(MenuPrincipalActivity.this, ListeVerbesActivity.class);
            startActivity(intent);
        });

        btnQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(MenuPrincipalActivity.this, QuizActivity.class);
            startActivity(intent);
        });

        btnTraduction.setOnClickListener(v -> {
            Intent intent = new Intent(MenuPrincipalActivity.this, TraductionVerbeActivity.class);
            startActivity(intent);
        });
    }
}
