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
- [ ] Real painting added to `res/drawable/` (placeholder image for now)

**I will learn:** modelling data in a plain Java class, `List<>`, drawable resource ids (`R.drawable.x` is an `int`)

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

### 5. Quiz engine (plain Java, like `CalculatorEngine`) 🟡 current
- [ ] `QuizEngine` class with **no Android imports**
- [ ] Picks N random questions from the bank (no duplicates, N ≤ bank size)
- [ ] Keeps track of the current index, the chosen answers and the score
- [ ] Methods along the lines of: current question, submit answer, has next, is finished, get score
- [ ] JUnit tests: random selection gives N unique questions, scoring is correct, behaves at the last question

**I will learn:** `Collections.shuffle`, `subList`, separating logic from UI again, JUnit

### 6. Answers built at runtime ⬜
- [ ] For each question: clear the `RadioGroup`, then create one `RadioButton` per answer
- [ ] Works with 2 answers and with 5
- [ ] Next stays disabled until an answer is selected (if you chose "no skipping")
- [ ] Image shown or hidden per question

**I will learn:** creating views from Java (`new RadioButton(this)`), `removeAllViews()`, `setOnCheckedChangeListener`, `View.generateViewId()`

### 7. End-to-end run ⬜
- [ ] Finish on the last question opens a simple result screen with the score
- [ ] Name and score passed through Intent extras
- [ ] **Milestone: a full test runs from intro to score.** Commit and push

---

## Stage 3: Timer + saving results (Session 3, ~4h)

### 8. Timer ⬜
- [ ] `CountDownTimer` for the whole test, shown as `mm:ss`
- [ ] When time runs out: the test ends automatically and goes to the results (unanswered = wrong)
- [ ] Finishing early **cancels** the timer (otherwise it fires later and opens a second results screen)
- [ ] Optional: the timer text turns red in the last 30 seconds

**I will learn:** `CountDownTimer` (`onTick` / `onFinish`), `cancel()`, formatting time with `String.format`

### 9. Result screen ⬜
- [ ] Shows name, score X/N, percentage, time taken
- [ ] Buttons: New test · History
- [ ] Back from here doesn't return to the finished quiz

**I will learn:** Activity back stack, `finish()`, Intent flags (look up `FLAG_ACTIVITY_CLEAR_TOP`)

### 10. Saving results ⬜
- [ ] Table or storage with: name, test time (`long`), score, total questions
- [ ] Result saved **once** when a test ends (watch out for saving twice when the timer and the Finish button both trigger it)
- [ ] Helper class for saving and loading (e.g. `ResultsDb`), so Activities don't write SQL themselves

**I will learn:** `SQLiteOpenHelper` (`onCreate`, `onUpgrade`), `ContentValues`, `Cursor`. Or Room, if that's what the course uses

### 11. History screen ⬜
- [ ] List of past results, **newest first**
- [ ] Date shown in a readable format (e.g. `12/12/2026 14:05`)
- [ ] A message when there are no results yet
- [ ] Results still there after closing and reopening the app

**I will learn:** `ListView` + `ArrayAdapter` (or `RecyclerView`), `SimpleDateFormat`, `ORDER BY`

---

## Stage 4: Robustness + content (Session 4, ~4h)

### 12. Rotation + lifecycle ⬜
- [ ] Rotating mid-test keeps: the same questions, the current index, the selected answer, the score, the remaining time
- [ ] Questions are **not** re-randomised on rotation
- [ ] The timer doesn't restart or duplicate on rotation
- [ ] Decide what happens when the app goes to the background (a real exam clock keeps running)

**I will learn:** `onSaveInstanceState` (like the calculator) or `ViewModel`. Hint: storing the **end time** instead of "time left" makes both rotation and background easy

### 13. Back button during the test ⬜
- [ ] Back mid-test asks "Quit the test?" (or is blocked)
- [ ] Quitting doesn't save a result (or saves it as abandoned, your choice)

**I will learn:** `OnBackPressedDispatcher` / `OnBackPressedCallback`, `AlertDialog`

### 14. Full question bank ⬜
- [ ] 20+ questions, a mix of answer counts, several with images
- [ ] Images small (resize to ~600px wide) to avoid memory crashes
- [ ] Moved to JSON in `assets/` (if you chose that)
- [ ] Image sources noted (Wikimedia Commons / public domain for paintings)

**I will learn:** reading a file from `assets/`, `JSONArray` / `JSONObject`, looking up a drawable by name with `getIdentifier`

### 15. Testing pass ⬜
- [ ] Empty name on the form
- [ ] Time runs out on the last question
- [ ] Double-tapping Finish / Next fast
- [ ] Rotation on **every** screen
- [ ] Kill the app, reopen, check the history
- [ ] All JUnit tests pass

---

## Stage 5: Grade extras + submission (Session 5, ~4h)

### 16. Review wrong answers ⬜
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
