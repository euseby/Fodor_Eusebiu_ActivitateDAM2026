package com.eusebiu.lab4seminar;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ImaginiActivity extends AppCompatActivity {

    private List<ImagineDomeniu> lista = new ArrayList<>();
    private List<Bitmap> imagini = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ListView lv = findViewById(R.id.lvImagini);
        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://lcdn.altex.ro/media/catalog/product/1/0/100e7spro_1_9f2722e6.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/media/catalog/product/5/5/55m74hauxzg_8e6bf58c.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/media/catalog/product/u/e/ue55m80hauxxh_1_4ee99e37.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/media/catalog/product/q/e/qe50qn70hauxxh_1_67681326.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/media/catalog/product/k/x/kxa65pbcei_based288_ce130297.jpg");

        List<String> descrieriImagini = new ArrayList<>();
        descrieriImagini.add("https://en.wikipedia.org/wiki/OLED");
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());
        executor.execute(new Runnable() {
            @Override
            public void run() {
                for(String link : linkuriImagini){
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (MalformedURLException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista.add(new ImagineDomeniu("Imagine1",imagini.get(0),descrieriImagini.get(0)));
                        lista.add(new ImagineDomeniu("Imagine2",imagini.get(1),linkuriImagini.get(1)));
                        lista.add(new ImagineDomeniu("Imagine3",imagini.get(2),linkuriImagini.get(2)));
                        lista.add(new ImagineDomeniu("Imagine4",imagini.get(3),linkuriImagini.get(3)));
                        lista.add(new ImagineDomeniu("Imagine5",imagini.get(4),linkuriImagini.get(4)));
                        ImagineAdapter adapter = new ImagineAdapter(lista, getApplicationContext(), R.layout.image_ecran);
                        lv.setAdapter(adapter);
                    }
                });
            }
        });
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(getApplicationContext(), WebViewActivity.class);
            it.putExtra("link", lista.get(position).getLink());
            startActivity(it);
        });
    }
}