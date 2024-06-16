package com.example.gymapp.funciones;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;

import java.util.List;

public class SuplementoAdapter extends RecyclerView.Adapter<SuplementoAdapter.SuplementoViewHolder> {

    private List<Suplemento> suplementos;

    public SuplementoAdapter(List<Suplemento> suplementos) {
        this.suplementos = suplementos;
    }

    @NonNull
    @Override
    public SuplementoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_suplemento, parent, false);
        return new SuplementoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuplementoViewHolder holder, int position) {
        Suplemento suplemento = suplementos.get(position);
        holder.nombre.setText(suplemento.getNombre());
        holder.descripcion.setText(suplemento.getDescripcion());
        holder.infoCientifica.setText(suplemento.getInfoCientifica());
        holder.imagen.setImageResource(suplemento.getImagen());
    }

    @Override
    public int getItemCount() {
        return suplementos.size();
    }

    static class SuplementoViewHolder extends RecyclerView.ViewHolder {
        TextView nombre;
        TextView descripcion;
        TextView infoCientifica;
        ImageView imagen;

        SuplementoViewHolder(View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.nombre);
            descripcion = itemView.findViewById(R.id.descripcion);
            infoCientifica = itemView.findViewById(R.id.infoCientifica);
            imagen = itemView.findViewById(R.id.imagen);
        }
    }
}
