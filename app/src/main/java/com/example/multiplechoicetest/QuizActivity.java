package com.example.multiplechoicetest;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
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

    // Time limit for the whole test, in milliseconds (2 minutes)
    private static final long TEST_DURATION_MS = 2 * 60 * 1000;

    // The timer turns red when this many seconds are left
    private static final long WARNING_SECONDS = 30;

    private TextView tvCounter;
    private TextView tvTimer;
    private TextView tvQuestion;
    private ImageView ivQuestion;
    private RadioGroup rgAnswers;
    private Button btnNext;

    private QuizEngine engine;
    private CountDownTimer timer;
    private long startTime;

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
        tvTimer = findViewById(R.id.tv_timer);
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
        startTime = System.currentTimeMillis();
        startTimer();
    }

    // Stops the timer if the user leaves the quiz, so it can't fire later
    @Override
    protected void onDestroy() {
        timer.cancel();
        super.onDestroy();
    }

    private void startTimer() {
        timer = new CountDownTimer(TEST_DURATION_MS, 1000) {
            @Override
            public void onTick(long millisLeft) {
                showTimeLeft(millisLeft);
            }

            @Override
            public void onFinish() {
                finishTest();
            }
        };
        timer.start();
    }

    private void showTimeLeft(long millisLeft) {
        // Round up, so the last second shows 00:01 and not 00:00
        long secondsLeft = (millisLeft + 999) / 1000;
        tvTimer.setText(getString(R.string.timer_format, secondsLeft / 60, secondsLeft % 60));

        if (secondsLeft <= WARNING_SECONDS) {
            tvTimer.setTextColor(ContextCompat.getColor(this, R.color.timer_warning));
        }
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

    // Called by the Finish button or by the timer. Saves the result, then shows it
    private void finishTest() {
        // The test can end twice (Finish tapped as time runs out): only count the first
        if (isFinishing()) {
            return;
        }
        timer.cancel();

        // The timer can fire slightly late, so never report more than the limit
        long duration = Math.min(System.currentTimeMillis() - startTime, TEST_DURATION_MS);
        String name = getIntent().getStringExtra(EXTRA_EXAMINEE_NAME);

        ResultsDb db = new ResultsDb(this);
        db.save(new TestResult(name, startTime, engine.getScore(), engine.getTotal(), duration));
        db.close();

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_NAME, name);
        intent.putExtra(ResultActivity.EXTRA_SCORE, engine.getScore());
        intent.putExtra(ResultActivity.EXTRA_TOTAL, engine.getTotal());
        intent.putExtra(ResultActivity.EXTRA_DURATION, duration);
        startActivity(intent);
        finish();
    }
}