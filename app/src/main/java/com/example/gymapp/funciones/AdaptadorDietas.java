package com.example.gymapp.funciones;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.gymapp.R;

import java.util.ArrayList;

public class AdaptadorDietas extends ArrayAdapter<Dieta> {
    public AdaptadorDietas(Context context, ArrayList<Dieta> dietas) {
        super(context, 0, dietas);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Dieta dieta = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_dieta, parent, false);
        }

        TextView tvNombre = convertView.findViewById(R.id.tvNombre);
        TextView tvDescripcion = convertView.findViewById(R.id.tvDescripcion);

        tvNombre.setText(dieta.getNombre());
        tvDescripcion.setText(dieta.getDescripcion());

        return convertView;
    }
}
