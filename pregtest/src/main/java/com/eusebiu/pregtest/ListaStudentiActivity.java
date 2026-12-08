package com.eusebiu.pregtest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ListaStudentiActivity extends AppCompatActivity {
    private ArrayList<Student> listaStudenti;
    private StudentAdapter adapter;
    private int pozitieModificata = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_studenti);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent();
        if(intent.hasExtra("LISTA_STUDENTI")){
            listaStudenti = (ArrayList<Student>) intent.getSerializableExtra("LISTA_STUDENTI");
        }
        else {
            listaStudenti = new ArrayList<>();
        }
        ListView listview = findViewById(R.id.lvStudenti);
        adapter = new StudentAdapter(listaStudenti,this,R.layout.item_student);
        listview.setAdapter(adapter);
        listview.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentModifica = new Intent(this, AdaugaStudentActivity.class);
            intentModifica.putExtra("STUDENT_MODIFICAT",listaStudenti.get(position));
            pozitieModificata = position;
            startActivityForResult(intentModifica,202);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 202 && resultCode == RESULT_OK && data!=null){
            Student studentModificat = (Student) data.getSerializableExtra("STUDENT_NOU");
            listaStudenti.set(pozitieModificata,studentModificat);
            adapter.notifyDataSetChanged();
        }
    }
}