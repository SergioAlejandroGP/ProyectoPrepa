package com.example.gymapp.funciones;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;
import com.example.gymapp.db.DbRutinas;

import java.util.List;

public class RutinaAdapter extends RecyclerView.Adapter<RutinaAdapter.RutinaViewHolder> {
    private List<Rutina> listaRutinas;
    private Context context;

    public RutinaAdapter(List<Rutina> listaRutinas, Context context) {
        this.listaRutinas = listaRutinas;
        this.context = context;
    }

    public void actualizarLista(List<Rutina> nuevaListaRutinas) {
        listaRutinas.clear();
        listaRutinas.addAll(nuevaListaRutinas);
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public RutinaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vistaRutina = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rutina, parent, false);
        return new RutinaViewHolder(vistaRutina);
    }

    @Override
    public void onBindViewHolder(@NonNull RutinaViewHolder holder, int position) {
        Rutina rutinaActual = listaRutinas.get(position);
        holder.nombreRutina.setText(rutinaActual.getNombre());
        holder.descripcionRutina.setText(rutinaActual.getDescripcion());
        holder.tvEjercicios.setText(rutinaActual.getEjercicios());
        holder.tvSeriesRepeticiones.setText(rutinaActual.getSeriesRepeticiones());
        holder.tvDescanso.setText(rutinaActual.getDescanso());

        holder.botonEliminarRutina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DbRutinas dbRutinas = new DbRutinas(context);
                dbRutinas.eliminarRutina(rutinaActual.getNombre());
                listaRutinas.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, listaRutinas.size());
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaRutinas.size();
    }

    public void filtrarLista(List<Rutina> rutinasFiltradas) {
        listaRutinas = rutinasFiltradas;
        notifyDataSetChanged();
    }

    public static class RutinaViewHolder extends RecyclerView.ViewHolder {
        public TextView nombreRutina;
        public TextView descripcionRutina;
        public TextView tvEjercicios;
        public TextView tvSeriesRepeticiones;
        public TextView tvDescanso;
        public Button botonEliminarRutina;

        public RutinaViewHolder(@NonNull View itemView) {
            super(itemView);
            nombreRutina = itemView.findViewById(R.id.tvNombre);
            descripcionRutina = itemView.findViewById(R.id.tvDescripcion);
            tvEjercicios = itemView.findViewById(R.id.tvEjercicios);
            tvSeriesRepeticiones = itemView.findViewById(R.id.tvSeriesRepeticiones);
            tvDescanso = itemView.findViewById(R.id.tvDescanso);
            botonEliminarRutina = itemView.findViewById(R.id.buttonEliminarRutina);
        }
    }
}
