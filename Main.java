import java.util.List;
import java.util.Scanner;

/**
 * CodeAlpha - Task 1: Student Grade Tracker
 * Console-based program to input and manage student grades.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GradeTracker tracker = new GradeTracker();
    private static final String LINE =
            "---------------------------------------------------------------------------";

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("     STUDENT GRADE TRACKER - CodeAlpha    ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent(); break;
                case 2: addGrades(); break;
                case 3: viewStudent(); break;
                case 4: printSummaryReport(); break;
                case 5: printClassStatistics(); break;
                case 6: searchStudent(); break;
                case 7: removeStudent(); break;
                case 0:
                    running = false;
                    System.out.println("Exiting Student Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from the menu.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=============== MAIN MENU ===============");
        System.out.println("1. Add new student");
        System.out.println("2. Add grades to a student");
        System.out.println("3. View a student's details");
        System.out.println("4. Summary report of all students");
        System.out.println("5. Class statistics (average / highest / lowest)");
        System.out.println("6. Search student by name");
        System.out.println("7. Remove a student");
        System.out.println("0. Exit");
        System.out.println("=========================================");
    }

    // ---------------------------------------------------------------- actions

    private static void addStudent() {
        String name = readNonEmpty("Enter student name: ");
        Student s = tracker.addStudent(name);
        System.out.println("Student added with ID " + s.getId() + ".");

        int count = readInt("How many grades do you want to enter now? (0 to skip): ");
        for (int i = 1; i <= count; i++) {
            s.addGrade(readGrade("  Grade " + i + " (0-100): "));
        }
        if (count > 0) {
            System.out.printf("Saved %d grade(s). Current average: %.2f%n", count, s.getAverage());
        }
    }

    private static void addGrades() {
        Student s = pickStudent();
        if (s == null) return;
        int count = readInt("How many grades to add for " + s.getName() + "? ");
        for (int i = 1; i <= count; i++) {
            s.addGrade(readGrade("  Grade " + i + " (0-100): "));
        }
        System.out.printf("Grades updated. New average for %s: %.2f%n", s.getName(), s.getAverage());
    }

    private static void viewStudent() {
        Student s = pickStudent();
        if (s == null) return;
        System.out.println(LINE);
        System.out.println("ID      : " + s.getId());
        System.out.println("Name    : " + s.getName());
        System.out.println("Grades  : " + (s.hasGrades() ? s.getGrades() : "No grades yet"));
        if (s.hasGrades()) {
            System.out.printf("Average : %.2f%n", s.getAverage());
            System.out.printf("Highest : %.2f%n", s.getHighest());
            System.out.printf("Lowest  : %.2f%n", s.getLowest());
            System.out.println("Grade   : " + s.getLetterGrade());
        }
        System.out.println(LINE);
    }

    private static void printSummaryReport() {
        if (tracker.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println();
        System.out.println("                      SUMMARY REPORT OF ALL STUDENTS");
        System.out.println(LINE);
        System.out.printf("%-4s %-20s %-8s %-10s %-10s %-10s %-6s%n",
                "ID", "Name", "#Grades", "Average", "Highest", "Lowest", "Grade");
        System.out.println(LINE);
        for (Student s : tracker.getStudents()) {
            if (s.hasGrades()) {
                System.out.printf("%-4d %-20s %-8d %-10.2f %-10.2f %-10.2f %-6s%n",
                        s.getId(), shorten(s.getName()), s.getGrades().size(),
                        s.getAverage(), s.getHighest(), s.getLowest(), s.getLetterGrade());
            } else {
                System.out.printf("%-4d %-20s %-8d %-10s %-10s %-10s %-6s%n",
                        s.getId(), shorten(s.getName()), 0, "-", "-", "-", "-");
            }
        }
        System.out.println(LINE);
        printClassStatistics();
    }

    private static void printClassStatistics() {
        if (tracker.getGradedCount() == 0) {
            System.out.println("No grades recorded yet, so statistics are not available.");
            return;
        }
        Student top = tracker.getTopStudent();
        Student low = tracker.getLowestStudent();
        System.out.println("CLASS STATISTICS");
        System.out.println("Total students            : " + tracker.getStudents().size());
        System.out.println("Students with grades      : " + tracker.getGradedCount());
        System.out.printf("Class average             : %.2f%n", tracker.getClassAverage());
        System.out.printf("Highest score (any test)  : %.2f%n", tracker.getHighestScore());
        System.out.printf("Lowest score (any test)   : %.2f%n", tracker.getLowestScore());
        System.out.printf("Top performer             : %s (avg %.2f)%n", top.getName(), top.getAverage());
        System.out.printf("Needs improvement         : %s (avg %.2f)%n", low.getName(), low.getAverage());
        System.out.println(LINE);
    }

    private static void searchStudent() {
        String text = readNonEmpty("Enter name (or part of name) to search: ");
        List<Student> found = tracker.searchByName(text);
        if (found.isEmpty()) {
            System.out.println("No student matches \"" + text + "\".");
            return;
        }
        System.out.println("Found " + found.size() + " student(s):");
        for (Student s : found) {
            System.out.printf("  ID %d - %s - average %.2f (%s)%n",
                    s.getId(), s.getName(), s.getAverage(), s.getLetterGrade());
        }
    }

    private static void removeStudent() {
        Student s = pickStudent();
        if (s == null) return;
        tracker.removeStudent(s.getId());
        System.out.println("Removed " + s.getName() + ".");
    }

    // ---------------------------------------------------------------- helpers

    /** Lists students and asks the user to choose one by ID. */
    private static Student pickStudent() {
        if (tracker.isEmpty()) {
            System.out.println("No students added yet. Use option 1 first.");
            return null;
        }
        System.out.println("Students:");
        for (Student s : tracker.getStudents()) {
            System.out.println("  " + s.getId() + ". " + s.getName());
        }
        int id = readInt("Enter student ID: ");
        Student s = tracker.findById(id);
        if (s == null) {
            System.out.println("No student found with ID " + id + ".");
        }
        return s;
    }

    private static String shorten(String name) {
        return name.length() > 20 ? name.substring(0, 17) + "..." : name;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Please enter a non-negative number.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double readGrade(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (value < 0 || value > 100) {
                    System.out.println("Grade must be between 0 and 100.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number like 78 or 85.5.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
