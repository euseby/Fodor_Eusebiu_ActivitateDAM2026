package com.eusebiu.pregtestex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaFilmActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_film);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText etTitlu = findViewById(R.id.etTitlu);
        EditText etAn = findViewById(R.id.etAn);
        CheckBox cb3d = findViewById(R.id.cb3D);
        EditText etPret = findViewById(R.id.etPret);
        Button btnSalveaza = findViewById(R.id.btnSalveaza);

        btnSalveaza.setOnClickListener(v -> {
            String titlu = etTitlu.getText().toString();
            int an = Integer.parseInt(etAn.getText().toString());
            boolean cb3D = cb3d.isChecked();
            float pret = Float.parseFloat(etPret.getText().toString());

            Film filmNou = new Film(titlu,an,cb3D,pret);
            Intent intent = new Intent();
            intent.putExtra("FILM_NOU",filmNou);
            setResult(RESULT_OK,intent);
            Toast.makeText(this,"Adaugare cu succes!",Toast.LENGTH_LONG).show();
            finish();
        });
    }
}