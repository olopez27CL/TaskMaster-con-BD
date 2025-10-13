package com.omar.taskmaster;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class TaskListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        RecyclerView recyclerView = findViewById(R.id.rv_task_list);

        // Simula algunos datos de tareas, podemos agregar tambien
        List<Task> taskList = new ArrayList<>();
        taskList.add(new Task(1, "Estudiar para el examen", "Repasar la Unidad 1 y 2 de programación.", false));
        taskList.add(new Task(2, "Hacer la compra", "Comprar pan, leche y huevos.", false));
        taskList.add(new Task(3, "Llamar a Juan", "Recordarle sobre la reunión de mañana.", true));

        TaskAdapter adapter = new TaskAdapter(taskList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}