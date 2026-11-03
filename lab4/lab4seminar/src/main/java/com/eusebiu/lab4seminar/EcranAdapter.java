package com.eusebiu.lab4seminar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.List;

public class EcranAdapter extends BaseAdapter {
    private List<Ecran> listaEcrane;
    private Context ctx;
    private int resursaLayout;

    public EcranAdapter(List<Ecran> listaEcrane, Context ctx, int resursaLayout) {
        this.listaEcrane = listaEcrane;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }


    @Override
    public int getCount() {
        return listaEcrane.size();
    }

    @Override
    public Object getItem(int position) {
        return listaEcrane.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout,parent,false);

        TextView tvProducator = v.findViewById(R.id.tvProducatorItem);
        TextView tvDetails = v.findViewById(R.id.tvDetaliiItem);
        TextView tvRating = v.findViewById(R.id.tvRatingItem);
        CheckBox cbSmart = v.findViewById(R.id.cbSmartItem);
        Ecran ecranCurent = (Ecran) getItem(position);

        if(ecranCurent!=null){
            tvProducator.setText(ecranCurent.getProducator());
            String tipOled = ecranCurent.isEsteOled() ? "OLED" : "STANDARD";
            tvDetails.setText("Format: "+ecranCurent.getFormat() + " | "+ ecranCurent.getRezolutie()+" | " + tipOled);
            tvRating.setText("Rating: "+ ecranCurent.getRating() + "/5.0");
            cbSmart.setChecked(ecranCurent.isEsteSmart());
        }
        return v;
    }
}
