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
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

public class QuizActivity extends AppCompatActivity {

    // Key for the examinee's name in the Intent (used by ExamineeActivity too)
    public static final String EXTRA_EXAMINEE_NAME = "examinee_name";

    // The timer turns red when this many seconds are left
    private static final long WARNING_SECONDS = 30;

    private TextView tvCounter;
    private TextView tvTimer;
    private TextView tvQuestion;
    private ImageView ivQuestion;
    private RadioGroup rgAnswers;
    private Button btnNext;

    private QuizViewModel viewModel;
    private QuizEngine engine;
    private CountDownTimer timer;
    private AlertDialog quitDialog;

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

        // First time: creates a new test. After rotation: returns the same one
        viewModel = new ViewModelProvider(this).get(QuizViewModel.class);
        engine = viewModel.getEngine();

        rgAnswers.setOnCheckedChangeListener((group, checkedId) -> onAnswerChanged(checkedId));
        btnNext.setOnClickListener(v -> submitSelectedAnswer());
        findViewById(R.id.btn_quit_test).setOnClickListener(v -> askToQuit());

        // The phone's Back asks first too, instead of leaving straight away
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                askToQuit();
            }
        });

        showCurrentQuestion();
    }

    // The screen became visible: count down whatever time is left
    @Override
    protected void onStart() {
        super.onStart();
        if (viewModel.getTimeLeft() <= 0) {
            finishTest();
        } else {
            startTimer();
        }
    }

    // The screen is no longer visible (rotation, Home, end of test): stop updating it
    @Override
    protected void onStop() {
        stopTimer();
        if (quitDialog != null) {
            quitDialog.dismiss();
            quitDialog = null;
        }
        super.onStop();
    }

    private void askToQuit() {
        quitDialog = new AlertDialog.Builder(this)
                .setTitle(R.string.quit_title)
                .setMessage(R.string.quit_message)
                .setPositiveButton(R.string.btn_quit, (dialog, which) -> finish())
                .setNegativeButton(R.string.btn_continue, null)
                .show();
    }

    private void startTimer() {
        timer = new CountDownTimer(viewModel.getTimeLeft(), 1000) {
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

    private void stopTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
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
        // Nothing to show if the test already ended
        if (engine.isFinished()) {
            return;
        }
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

        showAnswers();
        btnNext.setText(engine.isLastQuestion() ? R.string.btn_finish : R.string.btn_next);
    }

    // Builds one RadioButton per answer, however many there are
    private void showAnswers() {
        rgAnswers.clearCheck();
        rgAnswers.removeAllViews();

        for (String answer : viewModel.getAnswers()) {
            RadioButton button = new RadioButton(this);
            button.setId(View.generateViewId());
            button.setText(answer);
            button.setTextSize(18);
            button.setSaveEnabled(false); // the ViewModel remembers the selection
            rgAnswers.addView(button, new RadioGroup.LayoutParams(
                    RadioGroup.LayoutParams.MATCH_PARENT,
                    RadioGroup.LayoutParams.WRAP_CONTENT));

            // After rotation, select the answer that was selected before
            if (answer.equals(viewModel.getSelectedAnswer())) {
                rgAnswers.check(button.getId());
            }
        }
    }

    // Next only works while an answer is selected (-1 means nothing is)
    private void onAnswerChanged(int checkedId) {
        btnNext.setEnabled(checkedId != -1);
        if (checkedId != -1) {
            RadioButton selected = rgAnswers.findViewById(checkedId);
            viewModel.setSelectedAnswer(selected.getText().toString());
        }
    }

    private void submitSelectedAnswer() {
        if (engine.isFinished() || viewModel.getSelectedAnswer() == null) {
            return;
        }

        viewModel.submitSelectedAnswer();

        if (engine.isFinished()) {
            finishTest();
        } else {
            showCurrentQuestion();
        }
    }

    // Called by the Finish button or when time runs out. Saves the result, then shows it
    private void finishTest() {
        // The test can end twice (Finish tapped as time runs out): only count the first
        if (isFinishing()) {
            return;
        }
        stopTimer();

        String name = getIntent().getStringExtra(EXTRA_EXAMINEE_NAME);
        long duration = viewModel.getTimeUsed();

        ResultsDb db = new ResultsDb(this);
        db.save(new TestResult(name, viewModel.getTestTime(),
                engine.getScore(), engine.getTotal(), duration));
        db.close();

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra(ResultActivity.EXTRA_NAME, name);
        intent.putExtra(ResultActivity.EXTRA_SCORE, engine.getScore());
        intent.putExtra(ResultActivity.EXTRA_TOTAL, engine.getTotal());
        intent.putExtra(ResultActivity.EXTRA_DURATION, duration);
        intent.putExtra(ResultActivity.EXTRA_REVIEW, engine.getReview());
        startActivity(intent);
        finish();
    }
}