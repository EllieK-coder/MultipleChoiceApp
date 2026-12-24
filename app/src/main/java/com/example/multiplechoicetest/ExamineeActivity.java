package com.example.multiplechoicetest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ExamineeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_examinee);

        // Keep the 24dp padding from the XML and add the system bars on top
        View root = findViewById(R.id.main);
        final int padLeft = root.getPaddingLeft();
        final int padTop = root.getPaddingTop();
        final int padRight = root.getPaddingRight();
        final int padBottom = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(
                    padLeft + systemBars.left,
                    padTop + systemBars.top,
                    padRight + systemBars.right,
                    padBottom + systemBars.bottom);
            return insets;
        });

        EditText etName = findViewById(R.id.et_name);
        Button btnStartTest = findViewById(R.id.btn_start_test);
        Button btnHistory = findViewById(R.id.btn_history);

        btnStartTest.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError(getString(R.string.error_name_required));
                return;
            }

            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra(QuizActivity.EXTRA_EXAMINEE_NAME, name);
            startActivity(intent);
            // No finish(): "New test" comes back to this form
        });

        // Opens the saved results. No name is needed for this
        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
    }
}