# ☕ Java QA Course — From Manual Tester to Automation Engineer

A Java course for manual testers who want to transition to test automation in Java.

## 🎯 Who is this for?

- Manual testers wanting to learn Java
- People familiar with OOP basics (classes, objects, inheritance)
- Future QA automation engineers

## � Quick Start

1. Clone this repository
2. Open in IntelliJ IDEA (`File → Open → java-qa-course-student`)
3. Wait for Maven to download dependencies
4. Run all tests: `mvn test` — you'll see **149 failing tests**
5. Your goal: **turn them all green**, lesson by lesson!

## 📋 Course Plan

| Lesson | Topic                              | Package            |
|--------|------------------------------------|--------------------|
| 1      | Collections and Domain Model       | `pl.kurs.lesson01` |
| 2      | Interfaces, Enums and Polymorphism | `pl.kurs.lesson02` |
| 3      | Stream API and Data Operations     | `pl.kurs.lesson03` |
| 4      | Exceptions and Validation          | `pl.kurs.lesson04` |
| 5      | Services and Business Logic        | `pl.kurs.lesson05` |
| 6      | Testing with JUnit 5 (deep dive)   | `pl.kurs.lesson06` |
| 7      | Final Project                      | `pl.kurs.lesson07` |

## 📖 Instructions

Each lesson has a detailed instruction file in the `lessons/` folder:

- [`lessons/lesson-01.md`](lessons/lesson-01.md) — Collections and Domain Model
- [`lessons/lesson-02.md`](lessons/lesson-02.md) — Interfaces, Enums and Polymorphism
- [`lessons/lesson-03.md`](lessons/lesson-03.md) — Stream API and Data Operations
- [`lessons/lesson-04.md`](lessons/lesson-04.md) — Exceptions and Validation
- [`lessons/lesson-05.md`](lessons/lesson-05.md) — Services and Business Logic
- [`lessons/lesson-06.md`](lessons/lesson-06.md) — Testing with JUnit 5 (deep dive)
- [`lessons/lesson-07.md`](lessons/lesson-07.md) — Final Project

> **Rule:** Don't peek at later lessons! Each one builds on the previous.

## 🛠 How to use

```bash
# Run all tests
mvn test

# Run tests for a single lesson only
mvn test -Dtest="pl.kurs.lesson01.*"

# In IntelliJ: right-click on the test file → Run
```

## 📁 Structure

```
├── lessons/                    # Step-by-step instructions per lesson
│   ├── lesson-01.md
│   ├── ...
│   └── lesson-07.md
└── src/
    ├── main/java/pl/kurs/
    │   ├── lesson01/          # Collections and Domain Model
    │   ├── lesson02/          # Interfaces, Enums, Polymorphism
    │   ├── lesson03/          # Stream API
    │   ├── lesson04/          # Exceptions and Validation
    │   ├── lesson05/          # Services and Business Logic
    │   ├── lesson06/          # ShoppingCart (TDD exercise)
    │   └── lesson07/          # Final Project
    └── test/java/pl/kurs/
        ├── lesson01/          # Tests for lesson 1
        ├── ...
        └── lesson07/          # Final project tests
```

## 💡 How to work

1. Open the instruction file for the current lesson (`lessons/lesson-XX.md`)
2. Open the source file(s) mentioned in the instructions
3. Find the `// TODO` comments and implement the methods
4. Run the tests for that lesson to check your work
5. Once all tests pass — move to the next lesson!

## ⚙️ Requirements

- Java 17+
- Maven 3.8+
- IDE: IntelliJ IDEA (recommended)

## 🏆 Goal

```bash
mvn test
# Tests run: 149, Failures: 0, Errors: 0 ← YOUR GOAL!
```
