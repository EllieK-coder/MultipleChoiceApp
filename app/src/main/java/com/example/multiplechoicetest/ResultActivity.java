package com.example.multiplechoicetest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "result_name";
    public static final String EXTRA_SCORE = "result_score";
    public static final String EXTRA_TOTAL = "result_total";
    public static final String EXTRA_DURATION = "result_duration";
    public static final String EXTRA_REVIEW = "result_review";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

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

        String name = getIntent().getStringExtra(EXTRA_NAME);
        int score = getIntent().getIntExtra(EXTRA_SCORE, 0);
        int total = getIntent().getIntExtra(EXTRA_TOTAL, 0);
        long seconds = getIntent().getLongExtra(EXTRA_DURATION, 0) / 1000;

        // 100f makes this a decimal division; with whole numbers 4/5 would give 0
        int percent = Math.round(100f * score / total);

        TextView tvName = findViewById(R.id.tv_result_name);
        TextView tvScore = findViewById(R.id.tv_result_score);
        TextView tvPercent = findViewById(R.id.tv_result_percent);
        TextView tvTime = findViewById(R.id.tv_result_time);

        tvName.setText(name);
        tvScore.setText(getString(R.string.result_score, score, total));
        tvPercent.setText(getString(R.string.result_percent, percent));
        tvTime.setText(getString(R.string.result_time, seconds / 60, seconds % 60));

        // Passes the answers on to the review screen
        Button btnReview = findViewById(R.id.btn_review);
        btnReview.setOnClickListener(v -> {
            Intent intent = new Intent(this, ReviewActivity.class);
            intent.putExtra(ReviewActivity.EXTRA_REVIEW,
                    getIntent().getSerializableExtra(EXTRA_REVIEW));
            startActivity(intent);
        });

        // The form is right below this screen, so closing this one returns to it
        Button btnNewTest = findViewById(R.id.btn_new_test);
        btnNewTest.setOnClickListener(v -> finish());

        Button btnHistory = findViewById(R.id.btn_history);
        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
    }
}