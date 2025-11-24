package com.omar.taskmaster;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListarActivity extends AppCompatActivity {

    ListView listView;
    Button btnIrAgregar;

    ArrayList<String> listaInformacion;
    ArrayList<Task> listaTareas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        listView = findViewById(R.id.listViewTareas);
        btnIrAgregar = findViewById(R.id.btnIrAgregar);

        // btn para ir agregaractivity
        btnIrAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListarActivity.this, AgregarActivity.class);
                startActivity(intent);
            }
        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Task tareaSeleccionada = listaTareas.get(position);

                Intent intent = new Intent(ListarActivity.this, VerActivity.class);
                intent.putExtra("ID_TAREA", tareaSeleccionada.getId());
                startActivity(intent);
            }
        });

        cargarDatos();
    }

    //actualizacion automatica de la lista
    @Override
    protected void onResume() {
        super.onResume();
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            Cursor cursor = db.rawQuery("SELECT * FROM TASKS", null);

            listaInformacion = new ArrayList<>();
            listaTareas = new ArrayList<>();

            if (cursor.moveToFirst()) {
                do {
                    int idIndex = cursor.getColumnIndex("id");
                    int nameIndex = cursor.getColumnIndex("name");
                    int descIndex = cursor.getColumnIndex("description");
                    int completedIndex = cursor.getColumnIndex("isCompleted");

                    if (idIndex != -1 && nameIndex != -1) {
                        int id = cursor.getInt(idIndex);
                        String name = cursor.getString(nameIndex);
                        String description = cursor.getString(descIndex);
                        int isCompletedInt = cursor.getInt(completedIndex);
                        boolean isCompleted = (isCompletedInt == 1);

                        Task task = new Task(id, name, description, isCompleted);
                        listaTareas.add(task);

                        String estado = isCompleted ? "Completado" : "Pendiente";
                        listaInformacion.add(task.getId() + " - " + task.getName() + " (" + estado + ")");
                    }
                } while (cursor.moveToNext());
            }

            cursor.close();
            db.close();

            //listar la lista en un listview
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    listaInformacion
            );
            listView.setAdapter(adapter);

        } catch (Exception e) {
            Toast.makeText(this, "Error al cargar lista: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}