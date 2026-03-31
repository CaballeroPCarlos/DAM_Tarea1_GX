package com.example.dam_tarea1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.ViewHolder> {

    ArrayList<Alumno> lista;

    public AlumnoAdapter(ArrayList<Alumno> lista) {
        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvCurso, tvPromedio, tvEstado;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvCurso = itemView.findViewById(R.id.tvCurso);
            tvPromedio = itemView.findViewById(R.id.tvPromedio);
            tvEstado = itemView.findViewById(R.id.tvEstado);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_alumno, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Alumno alumno = lista.get(position);

        holder.tvNombre.setText(alumno.getApellido());
        holder.tvCurso.setText(alumno.getCurso());
        holder.tvPromedio.setText(String.format("%.2f", alumno.getPromedio()));
        holder.tvEstado.setText(alumno.getEstado());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}