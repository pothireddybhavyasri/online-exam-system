<p align="center">
  <img src="./public/readme/animated-hero.svg" alt="Online Exam System — Java Swing MCQ Exam Platform. Role-based login. Question bank persistence. Instant scoring." width="100%">
</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-Swing%20App-007BA7?style=flat-square&labelColor=050505&logo=openjdk&logoColor=F8FAFC">
  <img alt="Storage" src="https://img.shields.io/badge/Persistence-questions.dat-00A6D6?style=flat-square&labelColor=050505">
  <img alt="Roles" src="https://img.shields.io/badge/Roles-Admin%20%26%20Student-8B5CF6?style=flat-square&labelColor=050505">
  <img alt="Branch" src="https://img.shields.io/badge/Source-javacode%20branch-FF2D75?style=flat-square&labelColor=050505">
</p>

<h3 align="center">A Java Swing desktop examination platform with Admin question bank management, Student MCQ navigation, serialization, and instant scoring.</h3>

<p align="center">
  <a href="#-the-problem">The problem</a> ·
  <a href="#-the-solution">The solution</a> ·
  <a href="#-how-it-works">How it works</a> ·
  <a href="#-multi-frame-exam-architecture">Multi-Frame Exam Architecture</a> ·
  <a href="#-workflow">Workflow</a> ·
  <a href="#-architecture">Architecture</a> ·
  <a href="#-local-setup--usage">Setup</a>
</p>

---

## ◆ The problem

Paper-based multiple-choice quizzes require manual distribution, tedious answer-key checking, and zero reusability for question banks.

Even simple practice assessments need clean separation between authoring questions and taking tests:

**How do admins curate questions persistently while students navigate, revise, and submit exams seamlessly?**

---

## ◆ The solution

Online Exam System (`OnlineExamSystem.java`) builds a complete multi-window Java Swing assessment platform backed by Java Object Serialization:

- Dual-role `LoginFrame` routing to `AdminFrame` or `StudentDashboard`
- `AdminFrame` for adding, updating, and deleting 4-option MCQs inside `QuestionBank`
- Automatic persistence to `questions.dat` via `ObjectOutputStream` / `ObjectInputStream` (with default starter questions on first run)
- `StudentDashboard` launching `ExamWindow` for untimed MCQ practice
- Bidirectional `Previous` / `Next` question navigation preserving selected answers and instant `Submit Exam` grading

```text
LoginFrame (Admin / Student)
       ↓
AdminFrame (CRUD) <-> QuestionBank (questions.dat)
       ↓
StudentDashboard -> Start Exam
       ↓
ExamWindow (Previous / Next Navigation)
       ↓
Submit Exam -> Instant Score Summary
```

Implemented in `OnlineExamSystem.java` on the `javacode` branch using standard Java Swing and `java.io` serialization.

---

## ◆ How it works

<p align="center">
  <b>Authenticate → Manage Bank → Persist (.dat) → Navigate MCQs → Submit → Score</b>
</p>

<table>
<tr>
<td width="33%" valign="top">

**Role-Based Login**

`LoginFrame` separates Administrator question management from Student exam sessions.

</td>
<td width="33%" valign="top">

**Admin Question CRUD**

`AdminFrame` provides `Add`, `Update`, `Delete`, and `Back` controls over the `QuestionBank`.

</td>
<td width="33%" valign="top">

**File Serialization**

`QuestionBank` saves and loads `Question` objects in `questions.dat`, seeding initial Java/OOPS questions automatically.

</td>
</tr>
<tr>
<td valign="top">

**Student Dashboard**

`StudentDashboard` lets learners start an exam session or log out cleanly.

</td>
<td valign="top">

**MCQ Navigation**

`ExamWindow` tracks selections across `Previous` and `Next` transitions without losing answers.

</td>
<td valign="top">

**Instant Evaluation**

`finishExam()` tallies correct answers immediately on submission and displays the score dialog.

</td>
</tr>
</table>

---

## ◆ Multi-Frame Exam Architecture

All classes live cleanly inside `OnlineExamSystem.java` across 5 coordinated components:

- `Question` & `QuestionBank` (`Serializable` models storing text, 4 options, and `correctIndex`).
- `LoginFrame`: Entry point invoked on the Swing EDT via `SwingUtilities.invokeLater`.
- `AdminFrame`: Question editor persisting changes immediately to `questions.dat`.
- `StudentDashboard` & `ExamWindow`: Student test runner with `Previous`, `Next`, and `Submit Exam` actions.

<table>
<tr>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/question-bank.svg" alt="Serialized QuestionBank" width="100%"></td>
<td width="50%" valign="top"><img src="./public/readme/feature-illustrations/exam-runner.svg" alt="Navigation & Instant Grading" width="100%"></td>
</tr>
</table>

---

## ◆ Workflow

<p align="center">
  <img src="./public/readme/workflow.svg" alt="Online Exam System Workflow" width="100%">
</p>

Serialized storage ensures question edits made by Admins are immediately available to Students in the next exam run.

---

## ◆ Why Online Exam System

Practice exam tools often hardcode questions inside UI code, making updates impossible without recompiling.

Online Exam System decouples the `QuestionBank` model and persists it to `questions.dat` while keeping both Admin and Student flows inside one lightweight Java Swing app.

**One question bank. Two role views. Instant MCQ grading.**

---

## ◆ Product

### Data Models (`Question`, `QuestionBank`)

Serializable question definitions and file-backed persistence (`questions.dat`).

### Admin Console (`LoginFrame`, `AdminFrame`)

Role authentication and CRUD question management.

### Exam Runner (`StudentDashboard`, `ExamWindow`)

Interactive MCQ stepping (`Previous` / `Next`) and instant score reporting.

---

## ◆ Technology

| Layer | Technology |
| --- | --- |
| Language | Java (JDK) |
| Desktop UI | Java Swing (`JFrame`, `JOptionPane`, `SwingUtilities`) |
| Persistence | Java Object Serialization (`questions.dat`) |
| Source Branch | `javacode` (`OnlineExamSystem.java`) |

---

## ◆ Architecture

<p align="center">
  <img src="./public/readme/architecture.svg" alt="Online Exam System System Architecture" width="100%">
</p>

- Source code resides on the `javacode` branch (`OnlineExamSystem.java`).

---

## ◆ Local Setup & Usage

Checkout the `javacode` branch where `OnlineExamSystem.java` is located:

```bash
git clone https://github.com/pothireddybhavyasri/online-exam-system.git
cd online-exam-system
git checkout javacode
javac OnlineExamSystem.java
java OnlineExamSystem
```

---

## ◆ Source

[**https://github.com/pothireddybhavyasri/online-exam-system**](https://github.com/pothireddybhavyasri/online-exam-system)

---

## ◆ Built with purpose

> **Effective assessment tools combine persistent question authoring with distraction-free testing and immediate feedback.**

**One question bank. Two workflows. Instant exam results.**
