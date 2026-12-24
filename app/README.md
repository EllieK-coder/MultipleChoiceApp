# Multiple Choice Test (Android)

An Android app that runs a timed multiple-choice test, with random questions, images and saved results.

Semester assignment (ΕΡΓΑΣΙΑ ΕΞΑΜΗΝΟΥ, ΣΥΝΤ. 1.1) for **Mobile Device Technology and Programming**
MSc Computer Science and Applications (Πληροφορική και Εφαρμογές), University of West Attica

**Author:** Elianna Kalodimou ([@EllieK-coder](https://github.com/EllieK-coder))

## Status
🟡 **Stage 3: Timer and saving results**, starting. Stages 1–2 done: a full test runs from intro to score. See [ROADMAP.md](../../../Downloads/ROADMAP.md).

## Requirements checklist
- [x] Opens on an activity showing the developer's student details
- [ ] Asks for and records the examinee's details _(asks ✅, saving comes in milestone 10)_
- [x] A fixed number of questions, picked at random from a question bank
- [x] Questions can have different numbers of answers, with exactly one correct answer each
- [x] Questions can include a related image
- [ ] The test runs on a time limit
- [x] The result is shown at the end of the test
- [ ] Saves and loads the examinee's name, the time of the test and the result

## Extra features
- [ ] Review of wrong answers
- [x] Form validation (empty name)
- [ ] Quit confirmation during the test
- [ ] Test survives screen rotation

## Tech
- Java, Android Studio
- Storage: _TBD (SQLiteOpenHelper / Room)_
- JUnit for the quiz logic

## Project structure (planned)
```
app/src/main/java/.../
  IntroActivity        student details (launcher)
  ExamineeActivity     examinee form
  QuizActivity         the test
  ResultActivity       score
  HistoryActivity      saved results
  Question             data model
  QuestionBank         loads the questions
  QuizEngine           quiz logic, no Android imports
  ResultsDb            saving / loading results
app/src/main/res/
  drawable/            question images
  layout/              one layout per activity
  values/              strings, colors, themes
app/src/test/          JUnit tests for QuizEngine
```

## Screenshots
_Coming at the end._

## What I learned
- **Setup:** creating and sharing a repo from Android Studio, starting from an empty remote, reusing `.gitattributes` across projects
- **Intro screen:** `LinearLayout` instead of `ConstraintLayout` for simple stacks, `gravity` vs `layout_gravity`, keeping XML padding when handling edge-to-edge insets, `final` locals in lambdas, `finish()` and the back stack
- **Examinee form:** `EditText` and `inputType` flags, trimming and validating input with `setError()`, guard clauses, passing data with Intent extras, `public static final` keys, renaming classes safely with Shift+F6
- **Question model:** immutable classes, constructor validation, local unit tests vs instrumented tests
- **Quiz screen:** fixed top and bottom with a scrolling middle, `GONE` vs `INVISIBLE`, one `showQuestion()` method for every question
- **Quiz engine:** `Collections.shuffle` + `subList` for random questions without duplicates, calculating the score from the answers, testing logic without an emulator
- **Runtime answers:** creating `RadioButton`s from Java, clearing a `RadioGroup` between questions, shuffling answers safely
- **Result screen:** passing several values with Intent extras, using the back stack for "New test"
