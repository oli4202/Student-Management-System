import java.util.*;

public class StudentManager {
    private List<Student> students;

    public StudentManager() {
        students = FileHandler.loadData("students.dat");
    }

    public void addStudent(Student s) { students.add(s); save(); }
    public void updateStudent(Student s, String newName) { s.setName(newName); save(); }
    public void deleteStudent(Student s) { students.remove(s); save(); }
    public List<Student> getAllStudents() { return students; }

    private void save() { FileHandler.saveData("students.dat", students); }
}
