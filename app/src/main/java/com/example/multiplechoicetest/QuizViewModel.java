package com.example.multiplechoicetest;

import android.os.SystemClock;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Holds the running test. Survives rotation, unlike QuizActivity
public class QuizViewModel extends ViewModel {

    // How many questions each test has (can't be more than the bank holds)
    private static final int QUESTIONS_PER_TEST = 10;

    // Time limit for the whole test, in milliseconds (5 minutes)
    private static final long TEST_DURATION_MS = 5 * 60 * 1000;

    private final QuizEngine engine =
            new QuizEngine(QuestionBank.getAll(), QUESTIONS_PER_TEST);

    // Date and time of the test, for the history
    private final long testTime = System.currentTimeMillis();

    // Stopwatch start. Not affected if someone changes the phone's clock
    private final long startedAt = SystemClock.elapsedRealtime();

    private List<String> answers;
    private String selectedAnswer;

    public QuizViewModel() {
        shuffleAnswers();
    }

    // Shuffled once per question, so rotating doesn't change the order
    private void shuffleAnswers() {
        answers = new ArrayList<>(engine.getCurrentQuestion().getAnswers());
        Collections.shuffle(answers);
    }

    // Gives the selected answer to the engine and prepares the next question
    public void submitSelectedAnswer() {
        engine.submitAnswer(selectedAnswer);
        selectedAnswer = null;
        if (!engine.isFinished()) {
            shuffleAnswers();
        }
    }

    public QuizEngine getEngine() {
        return engine;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public void setSelectedAnswer(String answer) {
        selectedAnswer = answer;
    }

    public long getTestTime() {
        return testTime;
    }

    // Time used so far, never more than the limit
    public long getTimeUsed() {
        return Math.min(SystemClock.elapsedRealtime() - startedAt, TEST_DURATION_MS);
    }

    public long getTimeLeft() {
        return TEST_DURATION_MS - getTimeUsed();
    }
}