import java.io.Serializable;
import java.time.LocalDate;

public class Enrollment implements Serializable {
    private Student student;
    private Course course;
    private LocalDate date;

    public Enrollment(Student student, Course course, LocalDate date) {
        this.student = student;
        this.course = course;
        this.date = date;
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getDate() { return date; }

    public void setDate(LocalDate date) { this.date = date; }

    @Override
    public String toString() {
        return student.getName() + " enrolled in " + course.getTitle() + " on " + date;
    }
}
