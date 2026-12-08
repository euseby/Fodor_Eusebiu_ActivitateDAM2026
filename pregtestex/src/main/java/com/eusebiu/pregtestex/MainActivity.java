package com.eusebiu.pregtestex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Film> filme = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnAdauga = findViewById(R.id.btnAdauga);
        Button btnVeziFilme = findViewById(R.id.btnVeziFilme);
        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(this, AdaugaFilmActivity.class);
            startActivityForResult(intent,200);
        });
        btnVeziFilme.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListaFilmeActivity.class);
            intent.putExtra("LISTA_FILME",filme);
            startActivityForResult(intent,201);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 200 && resultCode == RESULT_OK&& data!=null){
            Film f = (Film) data.getSerializableExtra("FILM_NOU");
            filme.add(f);
        }
    }
}