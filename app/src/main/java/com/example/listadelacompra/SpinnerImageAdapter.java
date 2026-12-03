package com.example.listadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class SpinnerImageAdapter extends BaseAdapter {

    private Context context;
    private String[] nombres;
    private int[] imagenes;

    public SpinnerImageAdapter(Context context, String[] nombres, int[] imagenes) {
        this.context = context;
        this.nombres = nombres;
        this.imagenes = imagenes;
    }

    @Override
    public int getCount() { return nombres.length; }

    @Override
    public Object getItem(int position) { return nombres[position]; }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.spinner_item, parent, false);
        }
        ((ImageView) convertView.findViewById(R.id.imgSpinner))
                .setImageResource(imagenes[position]);
        ((TextView) convertView.findViewById(R.id.tvSpinner))
                .setText(nombres[position]);
        return convertView;
    }
}