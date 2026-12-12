package com.example.multiplechoicetest;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QuizActivity extends AppCompatActivity {

    // Key for the examinee's name in the Intent (used by ExamineeActivity too)
    public static final String EXTRA_EXAMINEE_NAME = "examinee_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Step 2.8: TEMPORARY, proves the name arrived. Remove in milestone 4.
        String examineeName = getIntent().getStringExtra(EXTRA_EXAMINEE_NAME);
        Toast.makeText(this, "Examinee: " + examineeName, Toast.LENGTH_LONG).show();
    }
}