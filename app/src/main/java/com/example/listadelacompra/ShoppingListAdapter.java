package com.example.listadelacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Item> items;

    public ShoppingListAdapter(Context context, ArrayList<Item> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() { return items.size(); }

    @Override
    public Object getItem(int position) { return items.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_shopping, parent, false);
        }
        ImageView img = convertView.findViewById(R.id.imgItem);
        TextView nombre = convertView.findViewById(R.id.tvNombre);
        TextView cantidad = convertView.findViewById(R.id.tvCantidad);
        Button eliminar = convertView.findViewById(R.id.btnEliminar);

        Item item = items.get(position);
        img.setImageResource(item.getImagen());
        nombre.setText(item.getNombre());
        cantidad.setText(context.getString(R.string.qty_label) + " " + item.getCantidad());

        eliminar.setOnClickListener(v -> {
            items.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}