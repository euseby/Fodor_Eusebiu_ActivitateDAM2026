package com.eusebiu.extrafacultate;

import android.content.Intent;
import android.media.Rating;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class AdaugaInregistrare extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_inregistrare);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText etNume = findViewById(R.id.etNume);
        EditText etDomeniu = findViewById(R.id.etDomeniu);
        CheckBox cbBugetata = findViewById(R.id.cbesteBugetata);
        RatingBar rbRating = findViewById(R.id.rbRating);
        EditText etMedie = findViewById(R.id.etMedie);
        Button btnAdauga = findViewById(R.id.btnAdauga);

        btnAdauga.setOnClickListener(v -> {
            String nume = etNume.getText().toString();
            String domeniu = etDomeniu.getText().toString();
            boolean esteBugetata = cbBugetata.isChecked();
            float rating = rbRating.getRating();
            double medie = Double.parseDouble(etMedie.getText().toString());

            Facultate facNoua = new Facultate(nume,domeniu,esteBugetata,rating,medie);
            Toast.makeText(this,"Facultate adaugata cu succes!",Toast.LENGTH_LONG).show();
            Intent intent = new Intent();
            intent.putExtra("FACULTATE_NOUA", facNoua);
            setResult(RESULT_OK,intent);
            finish();
        });
    }
}