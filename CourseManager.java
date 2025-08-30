import java.util.*;

public class CourseManager {
    private List<Course> courses;

    public CourseManager() {
        courses = FileHandler.loadData("courses.dat");
    }

    public void addCourse(Course c) { courses.add(c); save(); }
    public void updateCourse(Course c, String newTitle) { c.setTitle(newTitle); save(); }
    public void deleteCourse(Course c) { courses.remove(c); save(); }
    public List<Course> getAllCourses() { return courses; }

    private void save() { FileHandler.saveData("courses.dat", courses); }
}
