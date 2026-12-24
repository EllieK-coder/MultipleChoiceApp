package com.example.multiplechoicetest;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class QuizActivity extends AppCompatActivity {

    // Key for the examinee's name in the Intent (used by ExamineeActivity too)
    public static final String EXTRA_EXAMINEE_NAME = "examinee_name";

    private TextView tvCounter;
    private TextView tvQuestion;
    private ImageView ivQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);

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

        tvCounter = findViewById(R.id.tv_counter);
        tvQuestion = findViewById(R.id.tv_question);
        ivQuestion = findViewById(R.id.iv_question);

        // TEMPORARY: show one fixed question. QuizEngine takes over in milestone 5.
        List<Question> questions = QuestionBank.getAll();
        int index = 4;
        showQuestion(questions.get(index), index + 1, questions.size());
    }

    private void showQuestion(Question question, int number, int total) {
        tvCounter.setText(getString(R.string.question_counter, number, total));
        tvQuestion.setText(question.getText());

        if (question.hasImage()) {
            ivQuestion.setImageResource(question.getImageResId());
            ivQuestion.setVisibility(View.VISIBLE);
        } else {
            ivQuestion.setVisibility(View.GONE);
        }
    }
}