package com.example.listadelacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Item> items = new ArrayList<>();
    private ShoppingListAdapter adapter;
    private EditText etNombre, etCantidad;
    private Spinner spinner;
    private int[] imagenes = {
            R.drawable.ic_fruta, R.drawable.ic_leche,
            R.drawable.ic_pan, R.drawable.ic_carne
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        spinner = findViewById(R.id.spinnerProductos);
        Button btnAnadir = findViewById(R.id.btnAnadir);
        ListView lista = findViewById(R.id.listaCompra);


        String[] nombres = getResources().getStringArray(R.array.products);
        spinner.setAdapter(new SpinnerImageAdapter(this, nombres, imagenes));
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                etNombre.setText(nombres[pos]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });


        adapter = new ShoppingListAdapter(this, items);
        lista.setAdapter(adapter);


        btnAnadir.setOnClickListener(v -> anadir());


        registerForContextMenu(lista);
    }

    private void anadir() {
        String nombre = etNombre.getText().toString().trim();
        String cantidad = etCantidad.getText().toString().trim();
        if (nombre.isEmpty() || cantidad.isEmpty()) return;

        int imagen = imagenes[spinner.getSelectedItemPosition()];
        items.add(new Item(nombre, cantidad, imagen));
        adapter.notifyDataSetChanged();
        etCantidad.setText("");
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem opcion) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) opcion.getMenuInfo();

        if (opcion.getItemId() == R.id.menu_add) {
            anadir();
            return true;
        } else if (opcion.getItemId() == R.id.menu_delete) {
            items.remove(info.position);
            adapter.notifyDataSetChanged();
            return true;
        }
        return super.onContextItemSelected(opcion);
    }
}