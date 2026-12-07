# CodeAlpha_StudentGradeTracker
# CodeAlpha_StudentGradeTracker

CodeAlpha Java Programming Internship, **Task 1: Student Grade Tracker**.

A console-based Java program to input and manage student grades.

## Features
- Add students and enter any number of grades (0–100) for each
- Stores data in `ArrayList`s (`ArrayList<Student>`, `ArrayList<Double>` per student)
- Calculates **average, highest and lowest** score for each student and for the whole class
- Letter grade (A+, A, B, C, D, F) based on the average
- **Summary report** of all students in a table
- Search by name, view one student, remove a student
- Input validation (no crashes on wrong input)

## Project structure
```
src/
  Student.java       – student data + average/highest/lowest/letter grade
  GradeTracker.java  – manages the list of students, class statistics
  Main.java          – console menu (entry point)
```

## How to run (JDK 8 or newer)
```
javac -d out src/*.java
java -cp out Main
```

## Author
[@anamika-y](https://github.com/anamika-y), CodeAlpha Java Programming Intern

Repository: https://github.com/anamika-y/CodeAlpha_StudentGradeTracker
