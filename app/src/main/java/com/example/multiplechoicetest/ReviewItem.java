package com.example.multiplechoicetest;

import java.io.Serializable;

// One question of a finished test: what was asked, what was answered, what was correct.
// Serializable, so a list of them can travel between screens in an Intent
public class ReviewItem implements Serializable {

    private final String questionText;
    private final int imageResId;
    private final String chosenAnswer;   // null if the time ran out before it was answered
    private final String correctAnswer;

    public ReviewItem(Question question, String chosenAnswer) {
        this.questionText = question.getText();
        this.imageResId = question.getImageResId();
        this.chosenAnswer = chosenAnswer;
        this.correctAnswer = question.getCorrectAnswer();
    }

    public String getQuestionText() {
        return questionText;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getChosenAnswer() {
        return chosenAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean isAnswered() {
        return chosenAnswer != null;
    }

    public boolean isCorrect() {
        return correctAnswer.equals(chosenAnswer);
    }
}