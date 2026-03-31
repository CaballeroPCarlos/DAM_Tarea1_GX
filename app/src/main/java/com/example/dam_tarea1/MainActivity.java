package com.example.dam_tarea1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Alumno> listaAlumnos;
    RecyclerView recycler;
    AlumnoAdapter adapter;
    Button btnAgregar;

    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inicializar lista
        if (savedInstanceState != null) {
            listaAlumnos = (ArrayList<Alumno>) savedInstanceState.getSerializable("lista");
            if (listaAlumnos == null) {
                listaAlumnos = new ArrayList<>();
            }
        } else {
            listaAlumnos = new ArrayList<>();
        }

        // Vincular vistas
        recycler = findViewById(R.id.recyclerAlumnos);
        btnAgregar = findViewById(R.id.btnAgregar);

        // Configurar RecyclerView
        adapter = new AlumnoAdapter(listaAlumnos);
        recycler.setAdapter(adapter);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {

                        Intent data = result.getData();

                        String apellido = data.getStringExtra("apellido");
                        String curso = data.getStringExtra("curso");
                        double n1 = data.getDoubleExtra("n1", 0);
                        double n2 = data.getDoubleExtra("n2", 0);
                        double n3 = data.getDoubleExtra("n3", 0);

                        Alumno alumno = new Alumno(apellido, curso, n1, n2, n3);

                        listaAlumnos.add(alumno);
                        adapter.notifyItemInserted(listaAlumnos.size() - 1);
                    }
                }
        );

        // Botón agregar
        btnAgregar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormActivity.class);
            launcher.launch(intent);
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("lista", listaAlumnos);
    }
}