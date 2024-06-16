package com.example.gymapp.funciones;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;
import com.example.gymapp.funciones.Exercise;

import java.util.List;

public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {

    private List<Exercise> exercises;
    private Context context;

    public ExerciseAdapter(Context context, List<Exercise> exercises) {
        this.context = context;
        this.exercises = exercises;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView exerciseImageView;
        public TextView exerciseNameTextView;

        public ViewHolder(View itemView) {
            super(itemView);
            exerciseImageView = itemView.findViewById(R.id.exerciseImageView);
            exerciseNameTextView = itemView.findViewById(R.id.exerciseNameTextView);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View exerciseView = inflater.inflate(R.layout.item_exercise, parent, false);

        // Return a new holder instance
        ViewHolder viewHolder = new ViewHolder(exerciseView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Get the data model based on position
        Exercise exercise = exercises.get(position);

        // Set item views based on your views and data model
        ImageView imageView = holder.exerciseImageView;
        imageView.setImageResource(exercise.getImageResId());

        TextView textView = holder.exerciseNameTextView;
        textView.setText(exercise.getName());
    }

    @Override
    public int getItemCount() {
        return exercises.size();
    }
}
