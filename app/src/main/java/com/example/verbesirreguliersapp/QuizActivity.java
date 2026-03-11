package com.example.verbesirreguliersapp;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;
import android.os.Handler;

public class QuizActivity extends AppCompatActivity {

    // UI
    TextView txtQuestion, txtResultat, txtChrono, txtScore;
    EditText champReponse;
    Button boutonValider, boutonSuivant;

    // Données
    ArrayList<Verbe> verbes = new ArrayList<>();
    int verbeIndex, tempsIndex;

    // Chrono
    Handler handler = new Handler();
    Runnable chronoRunnable;
    int secondesRestantes = 10;
    boolean questionActive = true;

    // Score
    int score = 0;
    int meilleurScore = 0;
    SharedPreferences prefs;
    SharedPreferences.Editor editor;

    // Son
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Jouer le son d’introduction
        mediaPlayer = MediaPlayer.create(this, R.raw.quiz_start);
        mediaPlayer.start();

        // UI
        txtQuestion = findViewById(R.id.txtQuestion);
        txtResultat = findViewById(R.id.txtResultat);
        txtChrono = findViewById(R.id.txtChrono);
        txtScore = findViewById(R.id.txtScore);
        champReponse = findViewById(R.id.champReponse);
        boutonValider = findViewById(R.id.boutonValider);
        boutonSuivant = findViewById(R.id.boutonSuivant);

        // Préférences
        prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        editor = prefs.edit();
        meilleurScore = prefs.getInt("meilleur_score", 0);
        txtScore.setText("Score : " + score + " | Meilleur : " + meilleurScore);

        // Données
        chargerVerbesDepuisCSV();
        genererNouvelleQuestion();

        // Bouton valider
        boutonValider.setOnClickListener(v -> {
            if (questionActive) {
                questionActive = false;
                handler.removeCallbacks(chronoRunnable);

                String reponse = champReponse.getText().toString().trim();
                String bonneReponse = getForme(verbes.get(verbeIndex), tempsIndex);

                if (reponse.equalsIgnoreCase(bonneReponse)) {
                    score++;
                    txtScore.setText("Score : " + score + " | Meilleur : " + meilleurScore);

                    if (score > meilleurScore) {
                        meilleurScore = score;
                        editor.putInt("meilleur_score", meilleurScore);
                        editor.apply();
                        afficherDialogReponse("✅ Correct ! 🎉 Nouveau record !");
                    } else {
                        afficherDialogReponse("✅ Correct !");
                    }
                } else {
                    afficherDialogReponse("❌ Faux. Réponse correcte : " + bonneReponse);
                }
            }
        });

        // Bouton suivant
        boutonSuivant.setOnClickListener(v -> {
            champReponse.setText("");
            txtResultat.setText("");
            genererNouvelleQuestion();
        });
    }

    void chargerVerbesDepuisCSV() {
        try {
            InputStream is = getAssets().open("verbes.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String ligne;
            boolean premiere = true;

            while ((ligne = reader.readLine()) != null) {
                if (premiere) {
                    premiere = false;
                    continue;
                }
                String[] champs = ligne.split(",");
                if (champs.length == 5) {
                    verbes.add(new Verbe(
                            champs[0].trim(),
                            champs[1].trim(),
                            champs[2].trim(),
                            champs[3].trim(),
                            champs[4].trim()
                    ));
                }
            }

            reader.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void genererNouvelleQuestion() {
        if (verbes.isEmpty()) return;

        Random random = new Random();
        verbeIndex = random.nextInt(verbes.size());
        tempsIndex = random.nextInt(4);
        questionActive = true;

        String tempsTexte;
        switch (tempsIndex) {
            case 0: tempsTexte = "à l'infinitif"; break;
            case 1: tempsTexte = "au prétérit"; break;
            case 2: tempsTexte = "au participe passé"; break;
            case 3: tempsTexte = "au futur"; break;
            default: tempsTexte = "";
        }

        txtQuestion.setText("Conjugue le verbe \"" + verbes.get(verbeIndex).infinitif + "\" " + tempsTexte + " :");
        txtScore.setText("Score : " + score + " | Meilleur : " + meilleurScore);
        demarrerChrono();
    }

    String getForme(Verbe v, int tempsIndex) {
        switch (tempsIndex) {
            case 0: return v.infinitif;
            case 1: return v.preterit;
            case 2: return v.participe;
            case 3: return v.futur;
            default: return "";
        }
    }

    void demarrerChrono() {
        secondesRestantes = 10;
        txtChrono.setText("Temps restant : " + secondesRestantes + "s");

        chronoRunnable = new Runnable() {
            @Override
            public void run() {
                secondesRestantes--;
                txtChrono.setText("Temps restant : " + secondesRestantes + "s");

                if (secondesRestantes > 0) {
                    handler.postDelayed(this, 1000);
                } else if (questionActive) {
                    questionActive = false;
                    String bonneReponse = getForme(verbes.get(verbeIndex), tempsIndex);
                    afficherDialogReponse("⏰ Temps écoulé ! Réponse : " + bonneReponse);
                }
            }
        };

        handler.postDelayed(chronoRunnable, 1000);
    }

    void afficherDialogReponse(String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Résultat");
        builder.setMessage(message);
        builder.setPositiveButton("OK", (dialog, which) -> {
            champReponse.setText("");
            txtResultat.setText("");
            genererNouvelleQuestion();
        });
        builder.setCancelable(false);
        builder.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        handler.removeCallbacks(chronoRunnable);
    }
}
