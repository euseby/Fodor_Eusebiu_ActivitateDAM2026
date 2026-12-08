package com.eusebiu.extrafacultate;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListaInregistrariActivity extends AppCompatActivity {
    ArrayList<Facultate> listaFac = new ArrayList<>();
    ArrayAdapter<Facultate> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_inregistrari);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListView lvLista = findViewById(R.id.lvLista);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,listaFac);
        lvLista.setAdapter(adapter);
        Button btnAdaugaLista = findViewById(R.id.btnAdaugaLista);
        btnAdaugaLista.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AdaugaInregistrare.class);
            startActivityForResult(intent,200);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 200 && resultCode == RESULT_OK && data!= null){
            Facultate facultateNoua = (Facultate) data.getSerializableExtra("FACULTATE_NOUA");
            listaFac.add(facultateNoua);
            adapter.notifyDataSetChanged();
        }
    }
}