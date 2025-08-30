import java.awt.*;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EnrollmentPanel extends JPanel {
    private StudentManager studentManager;
    private CourseManager courseManager;
    private EnrollmentManager enrollmentManager;
    private JTable table;
    private DefaultTableModel model;

    public EnrollmentPanel(StudentManager sm, CourseManager cm, EnrollmentManager em) {
        this.studentManager = sm;
        this.courseManager = cm;
        this.enrollmentManager = em;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"Student", "Course", "Date"}, 0);
        table = new JTable(model);
        refreshTable();

        JPanel form = new JPanel(new GridLayout(2, 4, 5, 5));

        JComboBox<Student> studentBox = new JComboBox<>();
        for (Student s : sm.getAllStudents()) studentBox.addItem(s);

        JComboBox<Course> courseBox = new JComboBox<>();
        for (Course c : cm.getAllCourses()) courseBox.addItem(c);

        JTextField dateField = new JTextField("YYYY-MM-DD");

        JButton addBtn = new JButton("Enroll");
        JButton updateBtn = new JButton("Update Date");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh Lists");

        form.add(new JLabel("Student:"));
        form.add(studentBox);
        form.add(new JLabel("Course:"));
        form.add(courseBox);
        form.add(new JLabel("Date:"));
        form.add(dateField);
        form.add(addBtn);
        form.add(updateBtn);
        form.add(deleteBtn);
        form.add(refreshBtn);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            Student s = (Student) studentBox.getSelectedItem();
            Course c = (Course) courseBox.getSelectedItem();
            LocalDate date = LocalDate.parse(dateField.getText());
            enrollmentManager.addEnrollment(new Enrollment(s, c, date));
            refreshTable();
        });

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Enrollment en = enrollmentManager.getAllEnrollments().get(row);
                en.setDate(LocalDate.parse(dateField.getText()));
                enrollmentManager.addEnrollment(en); // save change
                refreshTable();
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Enrollment en = enrollmentManager.getAllEnrollments().get(row);
                enrollmentManager.deleteEnrollment(en);
                refreshTable();
            }
        });

        refreshBtn.addActionListener(e -> {
            studentBox.removeAllItems();
            courseBox.removeAllItems();
            for (Student s : sm.getAllStudents()) studentBox.addItem(s);
            for (Course c : cm.getAllCourses()) courseBox.addItem(c);
            refreshTable();
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Enrollment en : enrollmentManager.getAllEnrollments()) {
            model.addRow(new Object[]{
                    en.getStudent().getName(),
                    en.getCourse().getTitle(),
                    en.getDate()
            });
        }
    }
}
