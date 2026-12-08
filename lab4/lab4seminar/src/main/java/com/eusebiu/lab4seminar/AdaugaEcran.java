package com.eusebiu.lab4seminar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class AdaugaEcran extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_ecran);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Intent intent = getIntent();
        if (intent.hasExtra("LISTA_MODIFICATA")) {
            Ecran ecranDeModificat = intent.getParcelableExtra("LISTA_MODIFICATA");

            if (ecranDeModificat != null) {
                EditText etProducator = findViewById(R.id.etProducator);
                CheckBox cbOled = findViewById(R.id.cbOled);
                RadioGroup rgFormat = findViewById(R.id.rgFormat);
                Spinner spinnerRezolutie = findViewById(R.id.spinnerRezolutie);
                Switch switchSmart = findViewById(R.id.switchSmart);
                RatingBar ratingBar = findViewById(R.id.ratingBar);

                etProducator.setText(ecranDeModificat.getProducator());
                cbOled.setChecked(ecranDeModificat.isEsteOled());
                switchSmart.setChecked(ecranDeModificat.isEsteSmart());
                ratingBar.setRating(ecranDeModificat.getRating());

                for (int i = 0; i < rgFormat.getChildCount(); i++) {
                    RadioButton rb = (RadioButton) rgFormat.getChildAt(i);
                    if (rb.getText().toString().equals(ecranDeModificat.getFormat())) {
                        rb.setChecked(true);
                        break;
                    }
                }

                for (int i = 0; i < spinnerRezolutie.getCount(); i++) {
                    if (spinnerRezolutie.getItemAtPosition(i).toString().equals(ecranDeModificat.getRezolutie())) {
                        spinnerRezolutie.setSelection(i);
                        break;
                    }
                }
            }
        }
    }
    public void salveazaDatele(View view){
        EditText etProducator = findViewById(R.id.etProducator);
        String producator = etProducator.getText().toString();

        CheckBox cbOled = findViewById(R.id.cbOled);
        boolean esteOled = cbOled.isChecked();

        RadioGroup rgFormat = findViewById(R.id.rgFormat);
        int radioIdSelectat = rgFormat.getCheckedRadioButtonId();
        RadioButton rbSelectat = findViewById(radioIdSelectat);
        String format =(rbSelectat != null) ? rbSelectat.getText().toString() : "Neselectat";
        Spinner spinnerRez = findViewById(R.id.spinnerRezolutie);
        String rezolutie = spinnerRez.getSelectedItem().toString();
        Switch switchSmart = findViewById(R.id.switchSmart);
        boolean esteSmart = switchSmart.isChecked();
        RatingBar ratingBar = findViewById(R.id.ratingBar);
        float rating = ratingBar.getRating();

        Ecran ecranNou = new Ecran(producator,esteOled,format,rezolutie,rating,esteSmart);
        //adaugare obiect ce nu este modificat in bd.
        if(!getIntent().hasExtra("LISTA_MODIFICATA")){
            EcranDatabase db = Room.databaseBuilder(getApplicationContext(),EcranDatabase.class,"ecrane.db")
                    .allowMainThreadQueries()
                    .build();
            long idNou = db.ecranDAO().insert(ecranNou);
            ecranNou.setId((int) idNou);
        }
        Intent intentReturn = new Intent();
        intentReturn.putExtra("OBIECT_NOU",ecranNou);
        setResult(RESULT_OK,intentReturn);
        finish();
    }
}