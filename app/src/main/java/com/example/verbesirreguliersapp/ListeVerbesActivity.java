package com.example.verbesirreguliersapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class ListeVerbesActivity extends AppCompatActivity {

    ListView listeVerbes;
    ArrayList<Verbe> verbes = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_verbes);

        listeVerbes = findViewById(R.id.listeVerbes);
        chargerVerbesDepuisCSV();

        ArrayAdapter<Verbe> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                verbes
        );
        listeVerbes.setAdapter(adapter);

        listeVerbes.setOnItemClickListener((parent, view, position, id) -> {
            Verbe v = verbes.get(position);
            Intent intent = new Intent(ListeVerbesActivity.this, DetailVerbeActivity.class);
            intent.putExtra("infinitif", v.infinitif);
            intent.putExtra("preterit", v.preterit);
            intent.putExtra("participe", v.participe);
            intent.putExtra("futur", v.futur);
            startActivity(intent);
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
}
