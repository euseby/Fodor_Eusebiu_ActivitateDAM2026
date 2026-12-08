package com.eusebiu.lab4seminar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class ListaEcrane extends AppCompatActivity {
    private ArrayList<Ecran> listaEcrane;
    //private ArrayAdapter<Ecran> adapter;
    private EcranAdapter adapter;
    private int pozitieModificata;
    private EcranDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_ecrane);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EcranDatabase db = Room.databaseBuilder(getApplicationContext(), EcranDatabase.class, "ecrane.db")
                .allowMainThreadQueries()
                .build();
        dao = db.ecranDAO();
        ListView listView = findViewById(R.id.lvEcrane);

        listaEcrane = new ArrayList<>(dao.getAll());
        Toast.makeText(this, "Ecrane in baza de date: " + dao.count(), Toast.LENGTH_SHORT).show();

        List<Ecran> rezultat = dao.getByProducator("samsung");
        Toast.makeText(this, "Ecrane Samsung: " + rezultat.size(), Toast.LENGTH_SHORT).show();
        //adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaEcrane);
        //listView.setAdapter(adapter);

        adapter = new EcranAdapter(listaEcrane,getApplicationContext(),R.layout.item_ecran);
        listView.setAdapter(adapter);
//        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                Ecran ecranSelectat = listaEcrane.get(position);
//                Toast.makeText(ListaEcrane.this, "Selectat:\n" + ecranSelectat.toString(), Toast.LENGTH_SHORT).show();
//            }
//        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intentModifica = new Intent(getApplicationContext(), AdaugaEcran.class);
                intentModifica.putExtra("LISTA_MODIFICATA",listaEcrane.get(position));
                pozitieModificata = position;
                startActivityForResult(intentModifica,209);
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                dao.delete(listaEcrane.get(position));
                listaEcrane.remove(position);
                adapter.notifyDataSetChanged();
                trimiteListaInapoi();
                Toast.makeText(ListaEcrane.this,"Obiect sters:\n",Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == RESULT_OK){
            if(requestCode == 209 && data!=null){
                //listaEcrane.set(pozitieModificata,(Ecran) data.getParcelableExtra("OBIECT_NOU"));
                Ecran ecranModificat = data.getParcelableExtra("OBIECT_NOU");
                ecranModificat.setId(listaEcrane.get(pozitieModificata).getId());
                dao.update(ecranModificat);
                listaEcrane.set(pozitieModificata, ecranModificat);

                adapter.notifyDataSetChanged();
                trimiteListaInapoi();
                Toast.makeText(this,"Ecran modificat",Toast.LENGTH_LONG).show();
            }
        }
    }

    private void trimiteListaInapoi(){
        Intent resultIntent = new Intent();
        resultIntent.putExtra("LISTA_MODIFICATA",listaEcrane);
        setResult(RESULT_OK,resultIntent);
    }
}