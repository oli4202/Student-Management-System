import java.util.*;

public class EnrollmentManager {
    private List<Enrollment> enrollments;

    public EnrollmentManager() {
        enrollments = FileHandler.loadData("enrollments.dat");
    }

    public void addEnrollment(Enrollment e) { enrollments.add(e); save(); }
    public void updateEnrollmentDate(Enrollment e, java.time.LocalDate newDate) { e.setDate(newDate); save(); }
    public void deleteEnrollment(Enrollment e) { enrollments.remove(e); save(); }
    public List<Enrollment> getAllEnrollments() { return enrollments; }

    private void save() { FileHandler.saveData("enrollments.dat", enrollments); }
}
