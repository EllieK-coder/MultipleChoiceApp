package com.example.multiplechoicetest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuizEngineTest {

    // A fake bank: "Q0", "Q1"... where the correct answer is always "right"
    private List<Question> bankOf(int size) {
        List<Question> bank = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            bank.add(new Question("Q" + i, Arrays.asList("right", "wrong"), 0));
        }
        return bank;
    }

    @Test
    public void picksRequestedNumber_withoutDuplicates() {
        QuizEngine engine = new QuizEngine(bankOf(20), 10);
        Set<String> seen = new HashSet<>();

        while (!engine.isFinished()) {
            seen.add(engine.getCurrentQuestion().getText());
            engine.submitAnswer("right");
        }

        assertEquals(10, engine.getTotal());
        assertEquals(10, seen.size());
    }

    @Test
    public void constructor_doesNotChangeTheBank() {
        List<Question> bank = bankOf(20);
        List<Question> before = new ArrayList<>(bank);

        new QuizEngine(bank, 10);

        assertEquals(before, bank);
    }

    @Test
    public void constructor_moreThanBankSize_throws() {
        assertThrows(IllegalArgumentException.class, () -> new QuizEngine(bankOf(3), 4));
    }

    @Test
    public void constructor_zeroQuestions_throws() {
        assertThrows(IllegalArgumentException.class, () -> new QuizEngine(bankOf(3), 0));
    }

    @Test
    public void score_countsOnlyCorrectAnswers() {
        QuizEngine engine = new QuizEngine(bankOf(3), 3);
        engine.submitAnswer("right");
        engine.submitAnswer("wrong");
        engine.submitAnswer("right");
        assertEquals(2, engine.getScore());
    }

    @Test
    public void score_unansweredQuestionsCountAsWrong() {
        QuizEngine engine = new QuizEngine(bankOf(5), 5);
        engine.submitAnswer("right");
        assertEquals(1, engine.getScore());
        assertEquals(5, engine.getTotal());
    }

    @Test
    public void submitAnswer_movesToNextQuestion() {
        QuizEngine engine = new QuizEngine(bankOf(3), 3);
        assertEquals(1, engine.getCurrentNumber());
        engine.submitAnswer("right");
        assertEquals(2, engine.getCurrentNumber());
    }

    @Test
    public void lastQuestion_thenFinished() {
        QuizEngine engine = new QuizEngine(bankOf(2), 2);
        assertFalse(engine.isLastQuestion());

        engine.submitAnswer("right");
        assertTrue(engine.isLastQuestion());
        assertFalse(engine.isFinished());

        engine.submitAnswer("right");
        assertTrue(engine.isFinished());
    }

    @Test
    public void afterFinish_noMoreQuestionsOrAnswers() {
        QuizEngine engine = new QuizEngine(bankOf(1), 1);
        engine.submitAnswer("right");

        assertThrows(IllegalStateException.class, engine::getCurrentQuestion);
        assertThrows(IllegalStateException.class, () -> engine.submitAnswer("right"));
        assertEquals(1, engine.getScore());
    }
}