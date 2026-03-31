package com.example.dam_tarea1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FormActivity extends AppCompatActivity {

    EditText etApellido, etCurso, etNota1, etNota2, etNota3;
    Button btnGuardar;

    Button btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etApellido = findViewById(R.id.etApellido);
        etCurso = findViewById(R.id.etCurso);
        etNota1 = findViewById(R.id.etNota1);
        etNota2 = findViewById(R.id.etNota2);
        etNota3 = findViewById(R.id.etNota3);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCancelar = findViewById(R.id.btnCancelar);

        btnGuardar.setOnClickListener(v -> {

            String apellido = etApellido.getText().toString();
            String curso = etCurso.getText().toString();
            String n1Str = etNota1.getText().toString();
            String n2Str = etNota2.getText().toString();
            String n3Str = etNota3.getText().toString();

            if (apellido.isEmpty() || curso.isEmpty() ||
                    n1Str.isEmpty() || n2Str.isEmpty() || n3Str.isEmpty()) {

                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            double n1 = Double.parseDouble(n1Str);
            double n2 = Double.parseDouble(n2Str);
            double n3 = Double.parseDouble(n3Str);

            if (!esNotaValida(n1) || !esNotaValida(n2) || !esNotaValida(n3)) {
                Toast.makeText(this, "Las notas deben estar entre 0 y 20", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent();

            intent.putExtra("apellido", apellido);
            intent.putExtra("curso", curso);
            intent.putExtra("n1", n1);
            intent.putExtra("n2", n2);
            intent.putExtra("n3", n3);

            setResult(RESULT_OK, intent);
            finish();
        });

        btnCancelar.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    private boolean esNotaValida(double n) {
        return n >= 0 && n <= 20;
    }
}
