package com.eusebiu.pregtest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaStudentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText etNume = findViewById(R.id.etNume);
        EditText etAnStudiu = findViewById(R.id.etAnStudiu);
        EditText etSpecializare = findViewById(R.id.etSpecializare);
        EditText etMedie = findViewById(R.id.etMedie);
        CheckBox cbIntegralist = findViewById(R.id.cbIntegralist);

        Button btnSalveaza = findViewById(R.id.btnSalveaza);
        //pentru modificare
        Intent intentPrimit = getIntent();
        if(intentPrimit.hasExtra("STUDENT_MODIFICAT")){
            Student studVechi = (Student) intentPrimit.getSerializableExtra("STUDENT_MODIFICAT");
            etNume.setText(studVechi.getNume());
            etAnStudiu.setText(String.valueOf(studVechi.getAnStudiu()));
            etSpecializare.setText(studVechi.getSpecializare());
            etMedie.setText(String.valueOf(studVechi.getMedie()));
            cbIntegralist.setChecked(studVechi.isEsteIntegralist());

        }
        btnSalveaza.setOnClickListener(v -> {
            String nume = etNume.getText().toString();
            int anStudiu = Integer.parseInt(etAnStudiu.getText().toString());
            String specializare = etSpecializare.getText().toString();
            float medie = Float.parseFloat(etMedie.getText().toString());
            boolean integralist = cbIntegralist.isChecked();

            Student studentNou = new Student(nume,anStudiu,medie,specializare,integralist);
            Intent intent = new Intent();
            intent.putExtra("STUDENT_NOU",studentNou);
            setResult(RESULT_OK,intent);
            finish();
        });
    }
}