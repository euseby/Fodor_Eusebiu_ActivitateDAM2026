package com.eusebiu.lab4seminar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImagineAdapter extends BaseAdapter {
    private List<ImagineDomeniu> listaImagini;
    private Context ctx;
    private int resursaLayout;

    public ImagineAdapter(List<ImagineDomeniu> listaImagini, Context ctx, int resursaLayout) {
        this.listaImagini = listaImagini;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    public List<ImagineDomeniu> getListaImagini() {
        return listaImagini;
    }

    public void setListaImagini(List<ImagineDomeniu> listaImagini) {
        this.listaImagini = listaImagini;
    }

    public Context getCtx() {
        return ctx;
    }

    public void setCtx(Context ctx) {
        this.ctx = ctx;
    }

    public int getResursaLayout() {
        return resursaLayout;
    }

    public void setResursaLayout(int resursaLayout) {
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public Object getItem(int position) {
        return listaImagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout,parent,false);
        ImageView iv = v.findViewById(R.id.imagineIV);
        TextView tv = v.findViewById(R.id.tvImageItem);
        ImagineDomeniu item = (ImagineDomeniu) getItem(position);
        if(item!=null){
            tv.setText(item.getTextAfisat());
            iv.setImageBitmap(item.getImagine());
        }
        return v;
    }
}
