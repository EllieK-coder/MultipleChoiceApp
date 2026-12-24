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
                "Το λειτουργικό σύστημα Android βασίζεται στον πυρήνα του Linux.",
                Arrays.asList("Σωστό", "Λάθος"),
                0));

        questions.add(new Question(
                "Στη Java, ο τελεστής == συγκρίνει πάντα το κείμενο δύο String.",
                Arrays.asList("Σωστό", "Λάθος"),
                1));

        questions.add(new Question(
                "Ποια γλώσσα υποστηρίζεται επίσημα για ανάπτυξη εφαρμογών Android, εκτός από τη Java;",
                Arrays.asList("Swift", "Kotlin", "Ruby"),
                1));

        questions.add(new Question(
                "Ποιο από τα παρακάτω διατηρεί τα δεδομένα του όταν περιστρέφεται η συσκευή;",
                Arrays.asList("Activity", "ViewModel", "RadioButton"),
                1));

        questions.add(new Question(
                "Ποια μέθοδος καλείται πρώτη όταν δημιουργείται ένα Activity;",
                Arrays.asList("onStart()", "onResume()", "onCreate()", "onPause()"),
                2));

        questions.add(new Question(
                "Σε ποιο αρχείο δηλώνονται όλα τα activities μιας εφαρμογής Android;",
                Arrays.asList("strings.xml", "themes.xml", "build.gradle.kts", "AndroidManifest.xml"),
                3));

        questions.add(new Question(
                "Ποια μονάδα συνιστάται για το μέγεθος του κειμένου στο Android;",
                Arrays.asList("sp", "dp", "px", "mm"),
                0));

        questions.add(new Question(
                "Ποιος είναι ο δυαδικός αριθμός 1010 στο δεκαδικό σύστημα;",
                Arrays.asList("5", "8", "10", "12"),
                2));

        questions.add(new Question(
                "Με ποια εντολή της SQL ταξινομούνται τα αποτελέσματα ενός ερωτήματος;",
                Arrays.asList("GROUP BY", "WHERE", "HAVING", "ORDER BY", "JOIN"),
                3));
    }

    private static void addGeneralQuestions(List<Question> questions) {
        questions.add(new Question(
                "Η Αφροδίτη είναι πιο κοντά στον Ήλιο από τον Ερμή.",
                Arrays.asList("Σωστό", "Λάθος"),
                1));

        questions.add(new Question(
                "Ποιος είναι ο μεγαλύτερος πλανήτης του ηλιακού μας συστήματος;",
                Arrays.asList("Κρόνος", "Δίας", "Ποσειδώνας"),
                1));

        questions.add(new Question(
                "Πόσες χορδές έχει μια συνηθισμένη κιθάρα;",
                Arrays.asList("4", "5", "6"),
                2));

        questions.add(new Question(
                "Ποιο είναι το χημικό σύμβολο του χρυσού;",
                Arrays.asList("Au", "Ag", "Go", "Gd"),
                0));

        questions.add(new Question(
                "Ποια χρονιά περπάτησε για πρώτη φορά άνθρωπος στη Σελήνη;",
                Arrays.asList("1959", "1965", "1969", "1972"),
                2));

        questions.add(new Question(
                "Ποιο είναι το μακρύτερο οστό του ανθρώπινου σώματος;",
                Arrays.asList("Κνήμη", "Βραχιόνιο", "Ωλένη", "Μηριαίο"),
                3));

        questions.add(new Question(
                "Ποια είναι η πρωτεύουσα της Αυστραλίας;",
                Arrays.asList("Σίδνεϊ", "Μελβούρνη", "Καμπέρα", "Περθ", "Μπρίσμπεϊν"),
                2));

        questions.add(new Question(
                "Ποια πόλη φιλοξένησε τους πρώτους σύγχρονους Ολυμπιακούς Αγώνες, το 1896;",
                Arrays.asList("Παρίσι", "Αθήνα", "Λονδίνο", "Ρώμη", "Στοκχόλμη"),
                1));
    }

    private static void addImageQuestions(List<Question> questions) {
        questions.add(new Question(
                "Σε ποιο μουσείο εκτίθεται αυτός ο πίνακας;",
                Arrays.asList("Πινακοθήκη Ουφίτσι, Φλωρεντία", "Λούβρο, Παρίσι",
                        "Μουσείο Πράδο, Μαδρίτη", "Εθνική Πινακοθήκη, Λονδίνο"),
                1,
                R.drawable.mona_lisa));

        questions.add(new Question(
                "Σε ποια χώρα ανήκει αυτή η σημαία;",
                Arrays.asList("Νορβηγία", "Φινλανδία", "Δανία", "Ισλανδία", "Σουηδία"),
                4,
                R.drawable.flag_1));

        questions.add(new Question(
                "Σε ποια χώρα της Βαλτικής ανήκει αυτή η σημαία;",
                Arrays.asList("Εσθονία", "Λετονία", "Λιθουανία"),
                0,
                R.drawable.flag_2));

        questions.add(new Question(
                "Ποια λογική πύλη αναπαριστά αυτό το σύμβολο;",
                Arrays.asList("AND", "OR", "XOR", "NAND"),
                2,
                R.drawable.logic_gate));

        questions.add(new Question(
                "Πόσο είναι το μήκος της πλευράς με το ερωτηματικό;",
                Arrays.asList("5", "6", "7"),
                0,
                R.drawable.triangle));

        questions.add(new Question(
                "Ποιος από αυτούς τους κόμβους είναι φύλλο του δέντρου;",
                Arrays.asList("A", "B", "D"),
                2,
                R.drawable.binary_tree));
    }
}