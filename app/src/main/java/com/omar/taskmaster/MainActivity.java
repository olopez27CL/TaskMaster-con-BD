package com.omar.taskmaster;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try {
            //creamos la bd
            SQLiteDatabase db = openOrCreateDatabase("TaskMasterDB", MODE_PRIVATE, null);

            String sql = "CREATE TABLE IF NOT EXISTS TASKS (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name VARCHAR, " +
                    "description VARCHAR, " +
                    "isCompleted INTEGER)";

            db.execSQL(sql);

        } catch (Exception e) {
            e.printStackTrace();
        }

        Thread splashThread = new Thread() {
            @Override
            public void run() {
                try {
                    //el wait de 5s
                    sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    //redirigir a listaractivity
                    Intent intent = new Intent(MainActivity.this, ListarActivity.class);
                    startActivity(intent);

                    finish();
                }
            }
        };

        splashThread.start();
    }
}