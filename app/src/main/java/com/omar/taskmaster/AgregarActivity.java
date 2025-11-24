package com.omar.taskmaster;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgregarActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarTarea();
            }
        });
    }

    private void guardarTarea() {
        String nombre = etNombre.getText().toString();
        String desc = etDescripcion.getText().toString();

        if (nombre.isEmpty() || desc.isEmpty()) {
            Toast.makeText(this, "Por favor completa los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            String sql = "INSERT INTO TASKS (name, description, isCompleted) VALUES (?, ?, 0)";

            Object[] args = {nombre, desc};

            db.execSQL(sql, args);

            Toast.makeText(this, "Tarea guardada", Toast.LENGTH_SHORT).show();
            db.close();

            //cerramos esta activity para volver a la lista
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}