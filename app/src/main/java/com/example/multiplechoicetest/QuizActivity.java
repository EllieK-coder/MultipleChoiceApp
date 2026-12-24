package com.example.multiplechoicetest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    // Key for the examinee's name in the Intent (used by ExamineeActivity too)
    public static final String EXTRA_EXAMINEE_NAME = "examinee_name";

    // How many questions each test has (raise it when the bank grows)
    private static final int QUESTIONS_PER_TEST = 5;

    private TextView tvCounter;
    private TextView tvQuestion;
    private ImageView ivQuestion;
    private RadioGroup rgAnswers;
    private Button btnNext;

    private QuizEngine engine;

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
        rgAnswers = findViewById(R.id.rg_answers);
        btnNext = findViewById(R.id.btn_next);

        // Next only works while an answer is selected (-1 means nothing is)
        rgAnswers.setOnCheckedChangeListener((group, checkedId) ->
                btnNext.setEnabled(checkedId != -1));

        btnNext.setOnClickListener(v -> submitSelectedAnswer());

        engine = new QuizEngine(QuestionBank.getAll(), QUESTIONS_PER_TEST);
        showCurrentQuestion();
    }

    // Asks the engine where we are and puts that question on screen
    private void showCurrentQuestion() {
        Question question = engine.getCurrentQuestion();

        tvCounter.setText(getString(R.string.question_counter,
                engine.getCurrentNumber(), engine.getTotal()));
        tvQuestion.setText(question.getText());

        if (question.hasImage()) {
            ivQuestion.setImageResource(question.getImageResId());
            ivQuestion.setVisibility(View.VISIBLE);
        } else {
            ivQuestion.setVisibility(View.GONE);
        }

        showAnswers(question);
        btnNext.setText(engine.isLastQuestion() ? R.string.btn_finish : R.string.btn_next);
    }

    // Builds one RadioButton per answer, however many there are
    private void showAnswers(Question question) {
        rgAnswers.clearCheck();
        rgAnswers.removeAllViews();

        // Shuffle a copy: the question's own list can't be modified
        List<String> answers = new ArrayList<>(question.getAnswers());
        Collections.shuffle(answers);

        for (String answer : answers) {
            RadioButton button = new RadioButton(this);
            button.setId(View.generateViewId());
            button.setText(answer);
            button.setTextSize(18);
            rgAnswers.addView(button, new RadioGroup.LayoutParams(
                    RadioGroup.LayoutParams.MATCH_PARENT,
                    RadioGroup.LayoutParams.WRAP_CONTENT));
        }
    }

    private void submitSelectedAnswer() {
        RadioButton selected = findViewById(rgAnswers.getCheckedRadioButtonId());
        if (selected == null) {
            return;
        }

        engine.submitAnswer(selected.getText().toString());

        if (engine.isFinished()) {
            finishTest();
        } else {
            showCurrentQuestion();
        }
    }

    // Opens the result screen and closes the quiz, so Back can't reopen it
    private void finishTest() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_NAME,
                getIntent().getStringExtra(EXTRA_EXAMINEE_NAME));
        intent.putExtra(ResultActivity.EXTRA_SCORE, engine.getScore());
        intent.putExtra(ResultActivity.EXTRA_TOTAL, engine.getTotal());
        startActivity(intent);
        finish();
    }
}