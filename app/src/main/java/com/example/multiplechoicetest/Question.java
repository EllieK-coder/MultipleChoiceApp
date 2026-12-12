package com.example.multiplechoicetest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Question {

    // Real resource ids are never 0, so 0 means "this question has no image"
    public static final int NO_IMAGE = 0;

    private final String text;
    private final List<String> answers;
    private final int correctIndex;
    private final int imageResId;

    // Constructor WITH an image
    public Question(String text, List<String> answers, int correctIndex, int imageResId) {
        if (answers == null || answers.size() < 2) {
            throw new IllegalArgumentException("A question needs at least 2 answers: " + text);
        }
        if (correctIndex < 0 || correctIndex >= answers.size()) {
            throw new IllegalArgumentException("correctIndex " + correctIndex
                    + " is out of range for: " + text);
        }

        this.text = text;
        // Copy the list, then wrap it so nobody can change the answers from outside
        this.answers = Collections.unmodifiableList(new ArrayList<>(answers));
        this.correctIndex = correctIndex;
        this.imageResId = imageResId;
    }

    // Constructor WITHOUT an image: reuses the one above
    public Question(String text, List<String> answers, int correctIndex) {
        this(text, answers, correctIndex, NO_IMAGE);
    }

    public String getText() {
        return text;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }

    public String getCorrectAnswer() {
        return answers.get(correctIndex);
    }

    public int getImageResId() {
        return imageResId;
    }

    public boolean hasImage() {
        return imageResId != NO_IMAGE;
    }

    // Checks by the answer's text, not its position, so answers can be shuffled later
    public boolean isCorrect(String chosenAnswer) {
        return getCorrectAnswer().equals(chosenAnswer);
    }
}