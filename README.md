# Clinic Patient Demo

A Java Swing desktop application built as a portfolio project to demonstrate core Java engineering practices without frameworks. Built over one weekend as interview preparation.

## What it demonstrates

- **Layered architecture** — model, data (DAO), service, UI, and exception packages
- **SQLite integration** — via JDBC with a UNIQUE constraint for data integrity
- **Custom checked exceptions** — `ValidationException` and `DuplicatePatientException`
- **Test-Driven Development** — 11 JUnit 5 tests written before implementation
- **Java Swing UI** — `JTabbedPane`, `JTable`, `GridBagLayout`, `BorderLayout`
- **Input validation** — Patient ID (6-digit numeric), name fields, optional date format
- **Composition Root pattern** — all dependencies wired in `Main`, injected via constructors
- **Internationalisation (i18n)** — English/Greek language toggle using `ResourceBundle`, switching all UI labels live

## Tech stack

- Java 25
- Maven
- SQLite (via xerial sqlite-jdbc)
- JUnit 5
- Java Swing

## Project structure

```
src/
├── main/java/com/iliana/clinicpatientdemo/
│   ├── model/          Patient POJO
│   ├── data/           DatabaseConnection, PatientDao
│   ├── service/        PatientService (validation + business logic)
│   ├── exception/      ValidationException, DuplicatePatientException
│   ├── ui/             MainWindow, PatientListPanel, AddPatientPanel
│   ├── util/           LanguageManager (i18n)
│   └── Main.java       Composition root - entry point
└── test/java/com/iliana/clinicpatientdemo/
    └── service/        PatientServiceTest (11 tests)
```

## How to run

1. Clone the repository
2. Open in IntelliJ IDEA
3. Run `Main.java`
4. The SQLite database (`clinic.db`) is created automatically on first run

## How to run tests

```bash
mvn test
```
