# Multiple Choice Test (Android)

An Android app that runs a timed multiple-choice test, with random questions, images and saved results. The app itself is in Greek.

Semester assignment (ΕΡΓΑΣΙΑ ΕΞΑΜΗΝΟΥ, ΣΥΝΤ. 1.1) for **Mobile Device Technology and Programming**
MSc Computer Science and Applications (Πληροφορική και Εφαρμογές), University of West Attica

**Author:** Ευαγγελία Άννα Καλοδήμου (Elianna Kalodimou) ([@EllieK-coder](https://github.com/EllieK-coder))

## Status
✅ **Version 1.0.** All the assignment's requirements are covered. See [ROADMAP.md](ROADMAP.md) for how it was built, step by step.

## Requirements checklist
- [x] Opens on an activity showing the developer's student details
- [x] Asks for and records the examinee's details
- [x] A fixed number of questions, picked at random from a question bank
- [x] Questions can have different numbers of answers, with exactly one correct answer each
- [x] Questions can include a related image
- [x] The test runs on a time limit
- [x] The result is shown at the end of the test
- [x] Saves and loads the examinee's name, the time of the test and the result

## Extra features
- [x] Review of every answer after a test
- [x] Form validation (empty name)
- [x] Quit confirmation during the test
- [x] Test survives screen rotation
- [x] Unanswered questions count as wrong when time runs out
- [x] Dark mode

## How to run
1. Open the project folder in Android Studio and wait for the Gradle sync.
2. Choose an emulator or a phone and click **Run**.
3. For the unit tests, right-click `app/src/test/java` and choose **Run**.

The test length and the time limit are two constants at the top of `QuizViewModel`.

## Tech
- Java, Android Studio
- Storage: SQLite, through `SQLiteOpenHelper`
- JUnit for the quiz logic

## Project structure
```
app/src/main/java/.../
  IntroActivity        student details (launcher)
  ExamineeActivity     examinee form
  QuizActivity         the test
  ResultActivity       score
  HistoryActivity      saved results
  Question             data model
  QuestionBank         all the questions
  QuizViewModel        holds the running test, survives rotation
  QuizEngine           quiz logic, no Android imports
  ReviewActivity       every question with the given and correct answer
  ReviewItem           one reviewed question
  ReviewAdapter        turns reviewed questions into list rows
  TestResult           one saved result
  ResultsDb            saving / loading results (SQLite)
  ResultAdapter        turns results into list rows
app/src/main/res/
  drawable/            question images
  layout/              one layout per activity
  values/              strings, colors, themes
  values-night/        dark mode colors
app/src/test/          JUnit tests for Question, QuizEngine and QuestionBank
```

## Image sources
- `mona_lisa.jpg`: Leonardo da Vinci, public domain (C2RMF photo, resized)
- `flag_1`, `flag_2`, `logic_gate`, `triangle`, `binary_tree`: drawn for this project

## Screenshots
| Student details | Examinee | Question |
|---|---|---|
| <img src="screenshots/intro.png" width="220"> | <img src="screenshots/form.png" width="220"> | <img src="screenshots/question.png" width="220"> |

| Result | Review | History |
|---|---|---|
| <img src="screenshots/result.png" width="220"> | <img src="screenshots/review.png" width="220"> | <img src="screenshots/history.png" width="220"> |

## What I learned
- **Setup:** creating and sharing a repo from Android Studio, starting from an empty remote, reusing `.gitattributes` across projects
- **Intro screen:** `LinearLayout` instead of `ConstraintLayout` for simple stacks, `gravity` vs `layout_gravity`, keeping XML padding when handling edge-to-edge insets, `final` locals in lambdas, `finish()` and the back stack
- **Examinee form:** `EditText` and `inputType` flags, trimming and validating input with `setError()`, guard clauses, passing data with Intent extras, `public static final` keys, renaming classes safely with Shift+F6
- **Question model:** immutable classes, constructor validation, local unit tests vs instrumented tests
- **Quiz screen:** fixed top and bottom with a scrolling middle, `GONE` vs `INVISIBLE`, one `showCurrentQuestion()` method for every question
- **Quiz engine:** `Collections.shuffle` + `subList` for random questions without duplicates, calculating the score from the answers, testing logic without an emulator
- **Runtime answers:** creating `RadioButton`s from Java, clearing a `RadioGroup` between questions, shuffling answers safely
- **Result screen:** passing several values with Intent extras, using the back stack for "New test"
- **Timer:** `CountDownTimer`, cancelling it when the test ends or the screen closes, one method for every way a test can end
- **Saving results:** `SQLiteOpenHelper`, `ContentValues`, `Cursor`, storing dates as numbers
- **History:** `ListView` with an adapter, row reuse, empty states
- **Images:** resizing pictures before adding them, because memory use depends on pixels and not on file size
- **Rotation:** keeping data in a `ViewModel`, because the activity is destroyed and rebuilt
- **Quit confirmation:** handling Back with `OnBackPressedCallback`, `AlertDialog`
- **Manifest:** every new screen has to be registered, or the app compiles but crashes when opening it
- **Testing:** unit tests for the rules, a manual checklist for the screens (rotation, double taps, empty input, time running out)
- **Review:** sending a list of objects between screens with `Serializable`
- **Polish:** one button style for the whole app through the theme, `values-night`, adaptive icons, accessibility
