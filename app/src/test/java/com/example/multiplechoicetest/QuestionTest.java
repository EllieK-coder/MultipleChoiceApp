package com.example.multiplechoicetest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestionTest {

    // A simple question used by most tests: correct answer is "Athens" (index 1)
    private Question sampleQuestion() {
        return new Question(
                "What is the capital of Greece?",
                Arrays.asList("Patras", "Athens", "Larissa"),
                1);
    }

    @Test
    public void isCorrect_rightAnswer_returnsTrue() {
        assertTrue(sampleQuestion().isCorrect("Athens"));
    }

    @Test
    public void isCorrect_wrongAnswer_returnsFalse() {
        assertFalse(sampleQuestion().isCorrect("Patras"));
    }

    @Test
    public void isCorrect_null_returnsFalse() {
        assertFalse(sampleQuestion().isCorrect(null));
    }

    @Test
    public void getCorrectAnswer_returnsTextAtCorrectIndex() {
        assertEquals("Athens", sampleQuestion().getCorrectAnswer());
    }

    @Test
    public void constructor_oneAnswer_throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Question("Bad question", Arrays.asList("Only one"), 0));
    }

    @Test
    public void constructor_correctIndexEqualToSize_throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Question("Bad index", Arrays.asList("A", "B", "C"), 3));
    }

    @Test
    public void constructor_negativeCorrectIndex_throws() {
        assertThrows(IllegalArgumentException.class, () ->
                new Question("Bad index", Arrays.asList("A", "B"), -1));
    }

    @Test
    public void constructorWithoutImage_hasNoImage() {
        assertFalse(sampleQuestion().hasImage());
    }

    @Test
    public void constructorWithImage_hasImage() {
        Question q = new Question("Who painted this?", Arrays.asList("A", "B"), 0, 12345);
        assertTrue(q.hasImage());
        assertEquals(12345, q.getImageResId());
    }

    @Test
    public void changingOriginalList_doesNotChangeQuestion() {
        List<String> original = new ArrayList<>(Arrays.asList("A", "B"));
        Question q = new Question("Copy test", original, 0);

        original.add("C");

        assertEquals(2, q.getAnswers().size());
    }

    @Test
    public void getAnswers_cannotBeModified() {
        assertThrows(UnsupportedOperationException.class, () ->
                sampleQuestion().getAnswers().add("Thessaloniki"));
    }
}