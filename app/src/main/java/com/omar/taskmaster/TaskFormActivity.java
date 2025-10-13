package com.omar.taskmaster;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TaskFormActivity extends AppCompatActivity {

    private EditText taskNameEditText;
    private EditText taskDescriptionEditText;
    private CheckBox taskCompletedCheckBox;
    private RadioGroup priorityRadioGroup;
    private RatingBar difficultyRatingBar;
    private ProgressBar progressBar;
    private ImageView taskIconImageView;
    private Spinner categorySpinner;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_form);

        taskNameEditText = findViewById(R.id.et_task_name);
        taskDescriptionEditText = findViewById(R.id.et_task_description);
        taskCompletedCheckBox = findViewById(R.id.cb_task_completed);
        priorityRadioGroup = findViewById(R.id.rg_priority);
        difficultyRatingBar = findViewById(R.id.rb_difficulty);
        progressBar = findViewById(R.id.pb_progress);
        taskIconImageView = findViewById(R.id.iv_task_icon);
        categorySpinner = findViewById(R.id.sp_category);
        saveButton = findViewById(R.id.btn_save_task);

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taskName = taskNameEditText.getText().toString();
                String taskDescription = taskDescriptionEditText.getText().toString();
                boolean isCompleted = taskCompletedCheckBox.isChecked();
                int selectedPriorityId = priorityRadioGroup.getCheckedRadioButtonId();
                String priority = "";
                if (selectedPriorityId != -1) {
                    RadioButton selectedRadioButton = findViewById(selectedPriorityId);
                    priority = selectedRadioButton.getText().toString();
                }
                float difficulty = difficultyRatingBar.getRating();
                int progress = progressBar.getProgress();
                String category = categorySpinner.getSelectedItem().toString();

                String message = String.format(
                        "Tarea: %s\nDescripción: %s\nCompletada: %s\nPrioridad: %s\nDificultad: %.1f\nProgreso: %d%%\nCategoría: %s",
                        taskName, taskDescription, isCompleted, priority, difficulty, progress, category
                );
                Toast.makeText(TaskFormActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }
}