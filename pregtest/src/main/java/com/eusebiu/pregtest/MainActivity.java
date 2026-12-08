package com.eusebiu.pregtest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<Student> listaStudenti = new ArrayList();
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
        Button btnLista = findViewById(R.id.btnLista);

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), AdaugaStudentActivity.class);
            startActivityForResult(intent,200);
        });
        btnLista.setOnClickListener(v -> {
            Intent intent = new Intent(getApplicationContext(), ListaStudentiActivity.class);
            intent.putExtra("LISTA_STUDENTI",listaStudenti);
            startActivityForResult(intent,201);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 200 && resultCode == RESULT_OK && data!=null){
            Student s = (Student) data.getSerializableExtra("STUDENT_NOU");
            listaStudenti.add(s);
            Toast.makeText(this,"Adaugare cu succes!",Toast.LENGTH_LONG).show();
        }
    }
}