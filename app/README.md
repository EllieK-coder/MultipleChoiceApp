# Multiple Choice Test (Android)

An Android app that runs a timed multiple-choice test, with random questions, images and saved results.

Semester assignment (ΕΡΓΑΣΙΑ ΕΞΑΜΗΝΟΥ, ΣΥΝΤ. 1.1) for **Mobile Device Technology and Programming**
MSc Computer Science and Applications (Πληροφορική και Εφαρμογές), University of West Attica

**Author:** Elianna Kalodimou ([@EllieK-coder](https://github.com/EllieK-coder))

## Status
🟡 **Stage 1: Foundation**, in progress (project created and running). See [ROADMAP.md](ROADMAP.md).

## Requirements checklist
- [ ] Opens on an activity showing the developer's student details
- [ ] Asks for and records the examinee's details
- [ ] A fixed number of questions, picked at random from a question bank
- [ ] com.example.multiplechoicetest.Question can have different numbers of answers, with exactly one correct answer each
- [ ] com.example.multiplechoicetest.Question can include a related image
- [ ] The test runs on a time limit
- [ ] The result is shown at the end of the test
- [ ] Saves and loads the examinee's name, the time of the test and the result

## Extra features
- [ ] Review of wrong answers
- [ ] Form validation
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
  com.example.multiplechoicetest.Question             data model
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
_Filled in after each milestone._
