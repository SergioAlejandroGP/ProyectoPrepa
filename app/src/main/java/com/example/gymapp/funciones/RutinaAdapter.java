package com.example.gymapp.funciones;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;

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
        holder.bind(rutina);

        holder.btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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

    public static class RutinaViewHolder extends RecyclerView.ViewHolder {
        private TextView tvNombre, tvDescripcion, tvEjercicios, tvSeriesRepeticiones, tvDescanso;
        private Button btnEliminar;

        public RutinaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvEjercicios = itemView.findViewById(R.id.tvEjercicios);
            tvSeriesRepeticiones = itemView.findViewById(R.id.tvSeriesRepeticiones);
            tvDescanso = itemView.findViewById(R.id.tvDescanso);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }

        public void bind(Rutina rutina) {
            tvNombre.setText(rutina.getNombre());
            tvDescripcion.setText(rutina.getDescripcion());
            tvEjercicios.setText(rutina.getEjercicios());
            tvSeriesRepeticiones.setText(rutina.getSeriesRepeticiones());
            tvDescanso.setText(rutina.getDescanso());
        }
    }
}
