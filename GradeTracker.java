import java.util.ArrayList;
import java.util.List;

/**
 * Stores all students in an ArrayList and calculates class-wide statistics.
 */
public class GradeTracker {

    private final ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    public Student addStudent(String name) {
        Student s = new Student(nextId++, name);
        students.add(s);
        return s;
    }

    public Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public List<Student> searchByName(String text) {
        List<Student> result = new ArrayList<>();
        String lower = text.toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(lower)) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean removeStudent(int id) {
        Student s = findById(id);
        return s != null && students.remove(s);
    }

    public List<Student> getStudents() {
        return students;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    /** Students that have at least one grade recorded. */
    private List<Student> gradedStudents() {
        List<Student> list = new ArrayList<>();
        for (Student s : students) {
            if (s.hasGrades()) {
                list.add(s);
            }
        }
        return list;
    }

    /** Average of every student's average. */
    public double getClassAverage() {
        List<Student> graded = gradedStudents();
        if (graded.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Student s : graded) {
            sum += s.getAverage();
        }
        return sum / graded.size();
    }

    /** Student with the highest average, or null if no grades exist. */
    public Student getTopStudent() {
        Student top = null;
        for (Student s : gradedStudents()) {
            if (top == null || s.getAverage() > top.getAverage()) {
                top = s;
            }
        }
        return top;
    }

    /** Student with the lowest average, or null if no grades exist. */
    public Student getLowestStudent() {
        Student low = null;
        for (Student s : gradedStudents()) {
            if (low == null || s.getAverage() < low.getAverage()) {
                low = s;
            }
        }
        return low;
    }

    /** Highest single mark across all students. */
    public double getHighestScore() {
        double max = Double.NEGATIVE_INFINITY;
        for (Student s : gradedStudents()) {
            max = Math.max(max, s.getHighest());
        }
        return max == Double.NEGATIVE_INFINITY ? 0 : max;
    }

    /** Lowest single mark across all students. */
    public double getLowestScore() {
        double min = Double.POSITIVE_INFINITY;
        for (Student s : gradedStudents()) {
            min = Math.min(min, s.getLowest());
        }
        return min == Double.POSITIVE_INFINITY ? 0 : min;
    }

    public int getGradedCount() {
        return gradedStudents().size();
    }
}
