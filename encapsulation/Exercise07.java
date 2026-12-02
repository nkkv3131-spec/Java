import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student {
    private int student_id;
    private String student_name;
    private List<Double> grades = new ArrayList<Double>();
    public Student(int id, String name) { student_id = id; student_name = name; }
    public int getStudentId() { return student_id; }
    public void setStudentId(int id) { student_id = id; }
    public String getStudentName() { return student_name; }
    public void setStudentName(String name) { student_name = name; }
    public List<Double> getGrades() {
        return Collections.unmodifiableList(new ArrayList<Double>(grades));
    }
    public void addGrade(double grade) {
        if (grade < 0 || grade > 100)
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        grades.add(grade);
    }
}
public class Exercise07 {
    public static void main(String[] args) {
        Student s = new Student(1, "Aarav");
        s.addGrade(85); s.addGrade(92.5); s.addGrade(78);
        System.out.println(s.getStudentId() + " | " + s.getStudentName() + " | Grades: " + s.getGrades());
        s.setStudentId(2); s.setStudentName("Diya");
        System.out.println(s.getStudentId() + " | " + s.getStudentName() + " | Grades: " + s.getGrades());
        // s.addGrade(110); // Uncomment to test grade validation.
    }
}
