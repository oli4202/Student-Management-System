import javax.swing.*;

public class MainApp extends JFrame {
    public MainApp() {
        setTitle("Student Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        StudentManager sm = new StudentManager();
        CourseManager cm = new CourseManager();
        EnrollmentManager em = new EnrollmentManager();

        tabs.add("Students", new StudentPanel(sm));
        tabs.add("Courses", new CoursePanel(cm));
        tabs.add("Enrollments", new EnrollmentPanel(sm, cm, em));

        add(tabs);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
