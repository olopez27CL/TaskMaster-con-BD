package com.omar.taskmaster;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditarActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion;
    CheckBox cbCompletado;
    Button btnGuardar;
    int idTarea = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etNombre = findViewById(R.id.etNombreEditar);
        etDescripcion = findViewById(R.id.etDescripcionEditar);
        cbCompletado = findViewById(R.id.cbCompletadoEditar);
        btnGuardar = findViewById(R.id.btnGuardarCambios);

        //recibir id
        idTarea = getIntent().getIntExtra("ID_TAREA", -1);

        //cargar datos en los campos
        cargarDatosActuales();

        //btn guardar
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarCambios();
            }
        });
    }

    private void cargarDatosActuales() {
        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);
            Cursor cursor = db.rawQuery("SELECT * FROM TASKS WHERE id = ?", new String[]{String.valueOf(idTarea)});

            if (cursor.moveToFirst()) {
                int nameIndex = cursor.getColumnIndex("name");
                int descIndex = cursor.getColumnIndex("description");
                int completedIndex = cursor.getColumnIndex("isCompleted");

                if (nameIndex != -1) {
                    etNombre.setText(cursor.getString(nameIndex));
                    etDescripcion.setText(cursor.getString(descIndex));
                    cbCompletado.setChecked(cursor.getInt(completedIndex) == 1);
                }
            }
            cursor.close();
            db.close();
        } catch (Exception e) {
            Toast.makeText(this, "Error al cargar datos", Toast.LENGTH_SHORT).show();
        }
    }

    private void guardarCambios() {
        String nuevoNombre = etNombre.getText().toString();
        String nuevaDesc = etDescripcion.getText().toString();
        int esCompletado = cbCompletado.isChecked() ? 1 : 0;

        if (nuevoNombre.isEmpty()) {
            Toast.makeText(this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            String sql = "UPDATE TASKS SET name = ?, description = ?, isCompleted = ? WHERE id = ?";
            Object[] args = {nuevoNombre, nuevaDesc, esCompletado, idTarea};

            db.execSQL(sql, args);

            Toast.makeText(this, "Tarea actualizada exitosamente", Toast.LENGTH_SHORT).show();
            db.close();

            finish(); //volvemos a la pantalla anterior

        } catch (Exception e) {
            Toast.makeText(this, "Error al actualizar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}