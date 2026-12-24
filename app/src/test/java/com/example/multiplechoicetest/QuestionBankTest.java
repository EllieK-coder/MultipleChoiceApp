package com.example.multiplechoicetest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class QuestionBankTest {

    private final List<Question> questions = QuestionBank.getAll();

    @Test
    public void hasAtLeast20Questions() {
        assertTrue(questions.size() >= 20);
    }

    @Test
    public void noQuestionAppearsTwice() {
        Set<String> texts = new HashSet<>();
        for (Question question : questions) {
            texts.add(question.getText());
        }
        assertEquals(questions.size(), texts.size());
    }

    // Scoring compares the text, so two equal answers would both count as correct
    @Test
    public void noAnswerAppearsTwiceInAQuestion() {
        for (Question question : questions) {
            Set<String> answers = new HashSet<>(question.getAnswers());
            assertEquals(question.getAnswers().size(), answers.size());
        }
    }
}