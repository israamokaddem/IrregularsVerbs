package com.example.verbesirreguliersapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class TraductionVerbeActivity extends AppCompatActivity {

    ListView listeTraduction;

    String[] verbes = {"be", "begin", "break", "bring", "buy"};
    String[] traductions = {"être", "commencer", "casser", "apporter", "acheter"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_traduction_verbe);

        listeTraduction = findViewById(R.id.listeTraduction);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                verbes
        );

        listeTraduction.setAdapter(adapter);

        listeTraduction.setOnItemClickListener((AdapterView<?> parent, android.view.View view, int position, long id) -> {
            String verbe = verbes[position];
            String traduction = traductions[position];

            Intent intent = new Intent(TraductionVerbeActivity.this, AfficherTraductionActivity.class);
            intent.putExtra("verbe", verbe);
            intent.putExtra("traduction", traduction);
            startActivity(intent);
        });
    }
}
