package com.eusebiu.pregtestex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaFilmeActivity extends AppCompatActivity {
    private ArrayList<Film> lista;
    private ArrayAdapter<Film> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_filme);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent();
        if(intent.hasExtra("LISTA_FILME")){
            lista = (ArrayList<Film>) intent.getSerializableExtra("LISTA_FILME");
        }
        else {
            lista = new ArrayList<>();
        }
        ListView listView = findViewById(R.id.lvFilme);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,lista);
        listView.setAdapter(adapter);
    }
}