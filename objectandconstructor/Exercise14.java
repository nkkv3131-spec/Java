import java.util.ArrayList;
import java.util.List;

class School {
    private List<String> students = new ArrayList<String>();
    private List<String> teachers = new ArrayList<String>();
    private List<String> classes = new ArrayList<String>();

    public void addStudent(String student) { students.add(student); }
    public boolean removeStudent(String student) { return students.remove(student); }
    public void addTeacher(String teacher) { teachers.add(teacher); }
    public boolean removeTeacher(String teacher) { return teachers.remove(teacher); }
    public void createClass(String className) { classes.add(className); }

    public void display() {
        System.out.println("Students: " + students);
        System.out.println("Teachers: " + teachers);
        System.out.println("Classes: " + classes);
    }
}

public class Exercise14 {
    public static void main(String[] args) {
        School school = new School();
        school.addStudent("Aarav");
        school.addStudent("Diya");
        school.addTeacher("Mr. Kumar");
        school.createClass("Class 10-A");
        school.removeStudent("Diya");
        school.display();
    }
}
