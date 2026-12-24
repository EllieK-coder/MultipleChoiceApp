package com.example.multiplechoicetest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// All the available questions. Each test picks some of them at random
public class QuestionBank {

    // Utility class: only static methods, so nobody should create a QuestionBank object
    private QuestionBank() {
    }

    public static List<Question> getAll() {
        List<Question> questions = new ArrayList<>();
        addProgrammingQuestions(questions);
        addGeneralQuestions(questions);
        addImageQuestions(questions);
        return questions;
    }

    // The number after the answers is the position of the correct one, counting from 0

    private static void addProgrammingQuestions(List<Question> questions) {
        questions.add(new Question(
                "The Android operating system is based on the Linux kernel.",
                Arrays.asList("True", "False"),
                0));

        questions.add(new Question(
                "In Java, == always compares the text of two Strings.",
                Arrays.asList("True", "False"),
                1));

        questions.add(new Question(
                "Which language is officially supported for Android development besides Java?",
                Arrays.asList("Swift", "Kotlin", "Ruby"),
                1));

        questions.add(new Question(
                "Which of these keeps its data when the phone rotates?",
                Arrays.asList("Activity", "ViewModel", "RadioButton"),
                1));

        questions.add(new Question(
                "Which method is called first when an Activity is created?",
                Arrays.asList("onStart()", "onResume()", "onCreate()", "onPause()"),
                2));

        questions.add(new Question(
                "Which file lists all the activities of an Android app?",
                Arrays.asList("strings.xml", "themes.xml", "build.gradle.kts", "AndroidManifest.xml"),
                3));

        questions.add(new Question(
                "Which unit is recommended for text size in Android?",
                Arrays.asList("sp", "dp", "px", "mm"),
                0));

        questions.add(new Question(
                "What is the binary number 1010 in decimal?",
                Arrays.asList("5", "8", "10", "12"),
                2));

        questions.add(new Question(
                "Which SQL keyword sorts the results of a query?",
                Arrays.asList("GROUP BY", "WHERE", "HAVING", "ORDER BY", "JOIN"),
                3));
    }

    private static void addGeneralQuestions(List<Question> questions) {
        questions.add(new Question(
                "Venus is closer to the Sun than Mercury.",
                Arrays.asList("True", "False"),
                1));

        questions.add(new Question(
                "Which is the largest planet in our solar system?",
                Arrays.asList("Saturn", "Jupiter", "Neptune"),
                1));

        questions.add(new Question(
                "How many strings does a standard guitar have?",
                Arrays.asList("4", "5", "6"),
                2));

        questions.add(new Question(
                "What is the chemical symbol for gold?",
                Arrays.asList("Au", "Ag", "Go", "Gd"),
                0));

        questions.add(new Question(
                "In which year did a person first walk on the Moon?",
                Arrays.asList("1959", "1965", "1969", "1972"),
                2));

        questions.add(new Question(
                "Which is the longest bone in the human body?",
                Arrays.asList("Tibia", "Humerus", "Spine", "Femur"),
                3));

        questions.add(new Question(
                "What is the capital of Australia?",
                Arrays.asList("Sydney", "Melbourne", "Canberra", "Perth", "Brisbane"),
                2));

        questions.add(new Question(
                "Which city hosted the first modern Olympic Games in 1896?",
                Arrays.asList("Paris", "Athens", "London", "Rome", "Stockholm"),
                1));
    }

    private static void addImageQuestions(List<Question> questions) {
        questions.add(new Question(
                "In which museum is this painting displayed?",
                Arrays.asList("Uffizi Gallery, Florence", "Louvre, Paris",
                        "Prado Museum, Madrid", "National Gallery, London"),
                1,
                R.drawable.mona_lisa));

        questions.add(new Question(
                "Which country does this flag belong to?",
                Arrays.asList("Norway", "Finland", "Denmark", "Iceland", "Sweden"),
                4,
                R.drawable.flag_1));

        questions.add(new Question(
                "Which Baltic country does this flag belong to?",
                Arrays.asList("Estonia", "Latvia", "Lithuania"),
                0,
                R.drawable.flag_2));

        questions.add(new Question(
                "Which logic gate does this symbol represent?",
                Arrays.asList("AND", "OR", "XOR", "NAND"),
                2,
                R.drawable.logic_gate));

        questions.add(new Question(
                "How long is the side marked with a question mark?",
                Arrays.asList("5", "6", "7"),
                0,
                R.drawable.triangle));

        questions.add(new Question(
                "Which of these nodes is a leaf of the tree?",
                Arrays.asList("A", "B", "D"),
                2,
                R.drawable.binary_tree));
    }
}