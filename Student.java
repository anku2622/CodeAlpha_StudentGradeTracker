import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a single student and the list of marks they have received.
 */
public class Student {

    private final int id;
    private final String name;
    private final ArrayList<Double> grades = new ArrayList<>();

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public boolean hasGrades() {
        return !grades.isEmpty();
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    public double getHighest() {
        return grades.isEmpty() ? 0 : Collections.max(grades);
    }

    public double getLowest() {
        return grades.isEmpty() ? 0 : Collections.min(grades);
    }

    /** Converts the average mark (out of 100) into a letter grade. */
    public String getLetterGrade() {
        if (grades.isEmpty()) {
            return "-";
        }
        double avg = getAverage();
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }
}
