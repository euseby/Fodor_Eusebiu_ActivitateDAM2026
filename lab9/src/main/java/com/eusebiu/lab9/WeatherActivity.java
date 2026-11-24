package com.eusebiu.lab9;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherActivity extends AppCompatActivity {
    public static final String API_KEY="";
    EditText etOras;
    Spinner spZile;
    Button btnCauta;
    TextView tvRezultat;

    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_weather);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        etOras = findViewById(R.id.etCity);
        spZile = findViewById(R.id.spDays);
        btnCauta = findViewById(R.id.btnSearch);
        tvRezultat = findViewById(R.id.tvResult);
        btnCauta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cautaVremea();
            }
        });
    }
    private void cautaVremea(){
        String oras = etOras.getText().toString();
        String metoda;
        if(spZile.getSelectedItemPosition()==0){
            metoda = "1day";
        }
        else {
            metoda = "5day";
        }
        executor.execute(new Runnable() {
            @Override
            public void run() {
                String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey="
                        + API_KEY + "&q=" + oras;
                try {
                    URL url = new URL(link);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    StringBuilder builder = new StringBuilder("");
                    String linie;
                    while ((linie = reader.readLine()) != null) {
                        builder.append(linie);
                    }
                    reader.close();

                    JSONArray vector = new JSONArray(builder.toString());
                    JSONObject obiect = vector.getJSONObject(0);
                    String cheieOras = obiect.getString("Key");
                    Log.d("LAB9", "Cheie oras: " + cheieOras);

                    String link2 = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                            + metoda + "/" + cheieOras + "?apikey=" + API_KEY + "&metric=true";
                    URL url2 = new URL(link2);
                    HttpURLConnection conn2 = (HttpURLConnection) url2.openConnection();
                    BufferedReader reader2 = new BufferedReader(new InputStreamReader(conn2.getInputStream()));
                    StringBuilder builder2 = new StringBuilder("");
                    while ((linie = reader2.readLine()) != null) {
                        builder2.append(linie);
                    }
                    reader2.close();

                    JSONObject raspuns = new JSONObject(builder2.toString());
                    JSONArray zile = raspuns.getJSONArray("DailyForecasts");

                    String rezultat = "Cheie oras: " + cheieOras + "\n\n";
                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        String data = zi.getString("Date").substring(0, 10);
                        JSONObject temperatura = zi.getJSONObject("Temperature");
                        double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                        double max = temperatura.getJSONObject("Maximum").getDouble("Value");
                        rezultat += data + "   Min: " + min + "°C   Max: " + max + "°C\n";
                    }

                    String finalRezultat = rezultat;
                    String finalCheie = cheieOras;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            tvRezultat.setText(finalRezultat);
                            // trimit datele inapoi in main
                            Intent intent = new Intent();
                            intent.putExtra("oras", oras);
                            intent.putExtra("cheie", finalCheie);
                            intent.putExtra("vreme", finalRezultat);
                            setResult(RESULT_OK, intent);
                            //finish();
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            tvRezultat.setText("Eroare: " + e.getMessage());
                        }
                    });
                }
            }
        });
    }
}