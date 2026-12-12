package com.example.multiplechoicetest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QuestionBank {

    // Utility class: only static methods, so nobody should create a QuestionBank object
    private QuestionBank() {
    }

    public static List<Question> getAll() {
        List<Question> questions = new ArrayList<>();

        // 2 answers (true/false)
        questions.add(new Question(
                "The Android operating system is based on the Linux kernel.",
                Arrays.asList("True", "False"),
                0));

        // 3 answers
        questions.add(new Question(
                "Which language is officially supported for Android development besides Java?",
                Arrays.asList("Swift", "Kotlin", "Ruby"),
                1));

        // 4 answers
        questions.add(new Question(
                "Which method is called first when an Activity is created?",
                Arrays.asList("onStart()", "onResume()", "onCreate()", "onPause()"),
                2));

        // 5 answers
        questions.add(new Question(
                "What is the capital of Greece?",
                Arrays.asList("Thessaloniki", "Patras", "Heraklion", "Athens", "Larissa"),
                3));

        // With an image
        questions.add(new Question(
                "Who painted this?",
                Arrays.asList("Vincent van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Claude Monet"),
                1,
                R.drawable.ic_launcher_background));

        return questions;
    }
}