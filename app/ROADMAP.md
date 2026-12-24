# Roadmap: Multiple Choice Test (Android, Java)

Semester assignment (ΕΡΓΑΣΙΑ ΕΞΑΜΗΝΟΥ, ΣΥΝΤ. 1.1) for Mobile Device Technology and Programming, UNIWA.
Built solo. Budget: **~20h in 5 sessions of ~4h** (or 7 sessions of ~3h).

Every milestone ends with something that runs, followed by a commit.

Legend: ✅ done · 🟡 current · ⬜ not started

---

## Decisions to make before coding (in Session 1)

| Decision | Options | Suggested default |
|---|---|---|
| Where the question bank lives | Hard-coded Java list · JSON file in `assets/` · pre-filled SQLite | Start with a **Java list** and move to **JSON in `assets/`** once the quiz works |
| Where results are saved | `SharedPreferences` · `SQLiteOpenHelper` · Room | Whichever one the course taught. If it taught none, use **`SQLiteOpenHelper`** |
| Timer type | One timer for the whole test · a timer per question | **Whole test** (simpler, and it matches "περιορισμένο χρόνο") |
| Questions per test / time limit | e.g. 10 questions / 5 min | Store both as **constants** in one place so they're easy to change |
| Can the user skip a question? | Yes (counts as wrong) · No (Next disabled until an answer is picked) | **No** for v1 |
| Shuffle the answers too? | Yes · No | **Yes**, but only once correctness is tracked by the answer itself, not by its position |
| "Time of the test" | Start time · end time | **Start time**, stored as a `long` (millis) |

---

## Stage 1: Foundation (Session 1, ~4h)

### 0. Project setup ✅
- [x] New project: Empty Views Activity, **Java**, sensible min SDK
- [x] Runs on the emulator or your phone
- [x] GitHub repo created, `.gitignore` checked, `.gitattributes` copied over from the calculator
- [x] `README.md` + `ROADMAP.md` in the **project root** (not in `app/`)
- [x] First commit + push

**I learned:** creating a repo straight from Android Studio, and starting with an empty remote so the first push isn't rejected.

### 1. Student info activity ✅
- [x] `IntroActivity` set as the launcher in `AndroidManifest.xml`
- [x] Shows university, programme, course, name, student ID
- [x] All text in `strings.xml`
- [x] Start button opens the next screen. Pressing Back from there doesn't return here
- [x] Insets add to the 24dp padding instead of replacing it

**I learned:** reading a view's padding before the insets listener, why lambdas need `final` (or effectively final) locals, `IntroActivity.this` vs `this`

### 2. Examinee form ✅
- [x] `MainActivity` renamed to `QuizActivity` (Shift+F6), layout renamed to `activity_quiz.xml`
- [x] `ExamineeActivity`: `EditText` for the examinee's name
- [x] Start Test button
- [x] Empty or spaces-only name blocked with `setError()`
- [x] Name passed on to the quiz with an **Intent extra**, key stored as a constant (`QuizActivity.EXTRA_EXAMINEE_NAME`)
- [x] Flow: Intro → Form → Quiz, Back from the quiz returns to the form

**I learned:** `EditText`, `inputType` flags, `getText().toString().trim()`, `setError()` + `getString()`, guard clauses with `return`, `putExtra` / `getStringExtra`, `public static final` constants, effectively final variables in lambdas, `Toast`

### 3. Question model + small bank ✅
- [x] `Question` class: text, list of answers, which answer is correct, optional image
- [x] Image stored as a drawable resource id, with a value that means "no image" (`NO_IMAGE = 0`)
- [x] Constructor rejects fewer than 2 answers or an out-of-range correct index
- [x] Answers copied and made unmodifiable, `isCorrect()` checks by text so answers can be shuffled later
- [x] 5 test questions: 2, 3, 4 and 5 answers, one with an image
- [x] Bank kept in its own class (`QuestionBank`) so the storage can change later without touching the UI
- [x] `QuestionTest`: 11 JUnit tests passing
- [x] Bank loads in the app without crashing (quiz screen shows "Question 5/5")
- [x] Real painting added to `res/drawable/`

**I learned:** modelling data in a plain Java class, `List<>`, drawable resource ids (`R.drawable.x` is an `int`)

---

## Stage 2: The quiz itself (Session 2, ~4h)

### 4. Quiz screen layout ✅
- [x] Top bar: "Question 3/10" and the timer text
- [x] `ImageView` (hidden when the question has no image)
- [x] Question `TextView`
- [x] An **empty** `RadioGroup` (answers get added from code)
- [x] Next / Finish button
- [x] Wrapped in a `ScrollView` so long questions + images fit on small screens

**I learned:** `layout_weight` for a flexible middle zone, `tools:text`, string placeholders (`%1$d`), `ImageView`, `View.VISIBLE` vs `View.GONE`, `RadioGroup`, `ScrollView`

### 5. Quiz engine (plain Java, like `CalculatorEngine`) ✅
- [x] `QuizEngine` class with **no Android imports**
- [x] Picks N random questions from the bank (no duplicates, N ≤ bank size)
- [x] Keeps track of the current index, the chosen answers and the score
- [x] Methods along the lines of: current question, submit answer, has next, is finished, get score
- [x] JUnit tests: random selection gives N unique questions, scoring is correct, behaves at the last question

**I learned:** `Collections.shuffle`, `subList`, separating logic from UI again, JUnit

### 6. Answers built at runtime ✅
- [x] For each question: clear the `RadioGroup`, then create one `RadioButton` per answer
- [x] Works with 2 answers and with 5
- [x] Next stays disabled until an answer is selected (if you chose "no skipping")
- [x] Image shown or hidden per question

**I learned:** creating views from Java (`new RadioButton(this)`), `removeAllViews()`, `setOnCheckedChangeListener`, `View.generateViewId()`

### 7. End-to-end run ✅
- [x] Finish on the last question opens a simple result screen with the score
- [x] Name and score passed through Intent extras
- [x] **Milestone: a full test runs from intro to score.** Commit and push

---

## Stage 3: Timer + saving results (Session 3, ~4h)

### 8. Timer ✅
- [x] `CountDownTimer` for the whole test, shown as `mm:ss`
- [x] When time runs out: the test ends automatically and goes to the results (unanswered = wrong)
- [x] Finishing early **cancels** the timer (otherwise it fires later and opens a second results screen)
- [x] Optional: the timer text turns red in the last 30 seconds

**I learned:** `CountDownTimer` (`onTick` / `onFinish`), `cancel()`, formatting time with `String.format`

### 9. Result screen ✅
- [x] Shows name, score X/N, percentage, time taken
- [x] Buttons: New test · History
- [x] Back from here doesn't return to the finished quiz

**I learned:** Activity back stack, `finish()`, decimal vs whole-number division, `System.currentTimeMillis()`

### 10. Saving results ✅
- [x] Table or storage with: name, test time (`long`), score, total questions
- [x] Result saved **once** when a test ends (watch out for saving twice when the timer and the Finish button both trigger it)
- [x] Helper class for saving and loading (e.g. `ResultsDb`), so Activities don't write SQL themselves

**I learned:** `SQLiteOpenHelper` (`onCreate`, `onUpgrade`), `ContentValues`, `Cursor`, saving once in the right activity

### 11. History screen ✅
- [x] List of past results, **newest first**
- [x] Date shown in a readable format (e.g. `12/12/2026 14:05`)
- [x] A message when there are no results yet
- [x] Results still there after closing and reopening the app

**I learned:** `ListView` + `ArrayAdapter`, reusing rows with `convertView`, `setEmptyView`, `SimpleDateFormat`, `ORDER BY`

---

## Stage 4: Robustness + content (Session 4, ~4h)

### 12. Rotation + lifecycle ✅
- [x] Running test moved to `QuizViewModel`, which survives rotation
- [x] Rotating mid-test keeps the questions, position, selected answer, score and remaining time
- [x] Questions and answer order are **not** re-randomised on rotation
- [x] Timer doesn't restart or duplicate: it counts down the time left, from `onStart` to `onStop`
- [x] In the background the time keeps passing, and the test ends on return if it ran out

**I learned:** `ViewModel` + `ViewModelProvider`, `onStart` / `onStop`, storing the start time instead of a countdown, `SystemClock.elapsedRealtime()`

### 13. Back button during the test ✅
- [x] Back mid-test asks "Quit the test?"
- [x] Visible Quit button on the quiz screen, opens the same question
- [x] Quitting doesn't save a result
- [x] The timer keeps running while the question is open

**I learned:** `OnBackPressedDispatcher` / `OnBackPressedCallback`, `AlertDialog`, `finish()` vs `finishTest()`

### 14. Full question bank ✅
- [x] 23 questions: 9 programming, 8 general knowledge, 6 with images
- [x] Between 2 and 5 answers per question
- [x] Images small (about 600px wide) to avoid memory crashes
- [x] Test is now 10 questions in 5 minutes
- [x] `QuestionBankTest`: 3 JUnit tests
- [x] Image sources noted in the README
- Kept as a Java class instead of JSON: simpler, and mistakes show up when it compiles

**I learned:** splitting a class by topic, testing data for mistakes, how pixels affect memory

### 15. Testing pass ✅
- [x] Intro, form and result screens scroll in landscape (`ScrollView` + `fillViewport`)
- [x] Double-tapping Start test opens only one quiz (`singleTop`)
- [x] Empty name and spaces-only name on the form
- [x] Very long name on the result and history screens
- [x] Time runs out on the last question: one result, one history entry
- [x] Double-tapping Next / Finish fast
- [x] Rotation on **every** screen
- [x] Close the app, reopen, check the history
- [x] All JUnit tests pass

**I learned:** `ScrollView` + `fillViewport`, `launchMode="singleTop"`, testing the awkward cases and not only the normal ones

---

## Stage 5: Grade extras + submission (Session 5, ~4h)

### 16. Review wrong answers 🟡 current
- [ ] From the result screen: a list of each question with your answer vs the correct one
- [ ] Wrong answers highlighted

**I will learn:** passing a list between Activities, or keeping it in the engine

### 17. Validation + polish ⬜
- [ ] Form validation with `setError()` instead of silently doing nothing
- [ ] Consistent styles (reuse the `CalcButton` idea: one shared button style)
- [ ] Colours in `colors.xml`, all text in `strings.xml`
- [ ] App icon and app name

### 18. Submission ⬜
- [ ] README updated with screenshots and the requirements checklist all ticked
- [ ] Clean final commit + tag (e.g. `v1.0`)
- [ ] Export the project as a zip (without `build/` folders) for **open eClass**
- [ ] Double-check that the student details on the intro screen are correct

---

## Spare time / if a session runs over
Use the 1–2h buffer for whatever went wrong. If nothing did, possible extras: categories, difficulty levels, dark mode, Greek + English strings.
