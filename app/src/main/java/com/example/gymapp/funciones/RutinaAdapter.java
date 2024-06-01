package com.example.gymapp.funciones;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;
import com.example.gymapp.funciones.Rutina;

import java.util.List;

public class RutinaAdapter extends RecyclerView.Adapter<RutinaAdapter.RutinaViewHolder> {
    private List<Rutina> listaRutinas;

    public RutinaAdapter(List<Rutina> listaRutinas) {
        this.listaRutinas = listaRutinas;
    }

    @NonNull
    @Override
    public RutinaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rutina, parent, false);
        return new RutinaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RutinaViewHolder holder, int position) {
        Rutina rutina = listaRutinas.get(position);
        holder.nombre.setText(rutina.getNombre());
        holder.descripcion.setText(rutina.getDescripcion());
        holder.ejercicios.setText(rutina.getEjercicios());
        holder.repeticiones.setText(rutina.getRepeticiones());
        holder.descansos.setText(rutina.getDescansos());
    }

    @Override
    public int getItemCount() {
        return listaRutinas.size();
    }

    public static class RutinaViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, descripcion, ejercicios, repeticiones, descansos;

        public RutinaViewHolder(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.nombre);
            descripcion = itemView.findViewById(R.id.descripcion);
            ejercicios = itemView.findViewById(R.id.ejercicios);
            repeticiones = itemView.findViewById(R.id.repeticiones);
            descansos = itemView.findViewById(R.id.descansos);
        }
    }
}
