package com.eusebiu.pregtest;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import java.util.List;

public class StudentAdapter extends BaseAdapter {
    private List<Student> listaStudenti;
    private Context ctx;
    private int resursaLayout;

    public StudentAdapter(List<Student> listaStudenti, Context ctx, int resursaLayout) {
        this.listaStudenti = listaStudenti;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return listaStudenti.size();
    }

    @Override
    public Object getItem(int position) {
        return listaStudenti.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout,parent,false);

        TextView tvNume = v.findViewById(R.id.tvNumeItem);
        TextView tvDetalii = v.findViewById(R.id.tvDetaliiItem);
        CheckBox cbIntegralist = v.findViewById(R.id.cbIntegralistItem);
        Student student = (Student) getItem(position);
        if(student!=null){
            tvNume.setText(student.getNume());
            tvDetalii.setText("An: "+ student.getAnStudiu()+ " medie: "+ student.getMedie()+ " specializare: "+ student.getSpecializare());
            cbIntegralist.setChecked(student.isEsteIntegralist());
        }
        return v;
    }
}
