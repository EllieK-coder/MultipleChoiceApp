package com.example.multiplechoicetest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizEngine {

    private final List<Question> questions;
    private final List<String> chosenAnswers = new ArrayList<>();
    private int currentIndex = 0;

    public QuizEngine(List<Question> bank, int questionCount) {
        if (questionCount < 1 || questionCount > bank.size()) {
            throw new IllegalArgumentException("Cannot pick " + questionCount
                    + " questions from a bank of " + bank.size());
        }

        // Shuffle a copy, then keep the first N: random and never the same one twice
        List<Question> shuffled = new ArrayList<>(bank);
        Collections.shuffle(shuffled);
        this.questions = new ArrayList<>(shuffled.subList(0, questionCount));
    }

    public Question getCurrentQuestion() {
        if (isFinished()) {
            throw new IllegalStateException("The test is finished");
        }
        return questions.get(currentIndex);
    }

    // Counts from 1, for "Question 3/10"
    public int getCurrentNumber() {
        return currentIndex + 1;
    }

    public int getTotal() {
        return questions.size();
    }

    public boolean isLastQuestion() {
        return currentIndex == questions.size() - 1;
    }

    public boolean isFinished() {
        return currentIndex >= questions.size();
    }

    // Saves the answer and moves to the next question
    public void submitAnswer(String answer) {
        if (isFinished()) {
            throw new IllegalStateException("The test is finished");
        }
        chosenAnswers.add(answer);
        currentIndex++;
    }

    // Questions that were never reached are not counted, so they score 0
    public int getScore() {
        int score = 0;
        for (int i = 0; i < chosenAnswers.size(); i++) {
            if (questions.get(i).isCorrect(chosenAnswers.get(i))) {
                score++;
            }
        }
        return score;
    }

    // Every question of the test with its answer. Unanswered ones have no chosen answer.
    // An ArrayList and not just a List, because an Intent needs a Serializable type
    public ArrayList<ReviewItem> getReview() {
        ArrayList<ReviewItem> review = new ArrayList<>();
        for (int i = 0; i < questions.size(); i++) {
            String chosen = i < chosenAnswers.size() ? chosenAnswers.get(i) : null;
            review.add(new ReviewItem(questions.get(i), chosen));
        }
        return review;
    }
}