package com.omar.taskmaster;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VerActivity extends AppCompatActivity {

    TextView tvNombre, tvDescripcion, tvEstado;
    Button btnEditar, btnEliminar;
    int idTarea = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver);

        tvNombre = findViewById(R.id.tvNombreDetalle);
        tvDescripcion = findViewById(R.id.tvDescripcionDetalle);
        tvEstado = findViewById(R.id.tvEstadoDetalle);
        btnEditar = findViewById(R.id.btnIrEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        idTarea = getIntent().getIntExtra("ID_TAREA", -1);

        //cargar los datos de la id
        cargarDetalle(idTarea);

        //btn editar
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //redireccionar a editaractivity
                Intent intent = new Intent(VerActivity.this, EditarActivity.class);
                intent.putExtra("ID_TAREA", idTarea);
                startActivity(intent);
            }
        });

        //btn eliminar
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (idTarea != -1) {
                    eliminarTarea(idTarea);
                }
            }
        });
    }

    //asegura que veamos los cambios nuevos
    @Override
    protected void onResume() {
        super.onResume();
        if (idTarea != -1) {
            cargarDetalle(idTarea);
        }
    }

    //metodo para consultar a la bd
    private void cargarDetalle(int id) {
        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            Cursor cursor = db.rawQuery("SELECT * FROM TASKS WHERE id = ?", new String[]{String.valueOf(id)});

            if (cursor.moveToFirst()) {
                int nameIndex = cursor.getColumnIndex("name");
                int descIndex = cursor.getColumnIndex("description");
                int completedIndex = cursor.getColumnIndex("isCompleted");

                if (nameIndex != -1) {
                    String name = cursor.getString(nameIndex);
                    String desc = cursor.getString(descIndex);
                    //convertir verdadero o falso la tarea
                    boolean isCompleted = (cursor.getInt(completedIndex) == 1);

                    tvNombre.setText(name);
                    tvDescripcion.setText(desc);
                    tvEstado.setText(isCompleted ? "Completada" : "Pendiente");
                }
            }
            cursor.close();
            db.close();

        } catch (Exception e) {
            Toast.makeText(this, "Error al cargar detalle", Toast.LENGTH_SHORT).show();
        }
    }

    //metodo para borrar la tarea
    private void eliminarTarea(int id) {
        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            // DELETE FROM TASKS WHERE id = ?
            String sql = "DELETE FROM TASKS WHERE id = ?";
            db.execSQL(sql, new Object[]{id});

            db.close();

            Toast.makeText(this, "Tarea eliminada correctamente", Toast.LENGTH_SHORT).show();

            //cierra esta pantalla y vuelve a la lista
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Error al eliminar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}