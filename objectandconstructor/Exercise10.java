import java.util.ArrayList;
import java.util.List;

class Student {
    private String name;
    private String grade;
    private List<String> courses = new ArrayList<String>();

    public Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    public void addCourse(String course) {
        if (!courses.contains(course)) courses.add(course);
    }
    public boolean removeCourse(String course) { return courses.remove(course); }
    public void display() {
        System.out.println(name + " | Grade: " + grade + " | Courses: " + courses);
    }
}

public class Exercise10 {
    public static void main(String[] args) {
        Student student = new Student("Kiran", "A");
        student.addCourse("Java");
        student.addCourse("Mathematics");
        student.addCourse("Database Systems");
        student.removeCourse("Mathematics");
        student.display();
    }
}
