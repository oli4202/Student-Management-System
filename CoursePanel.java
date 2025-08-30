import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CoursePanel extends JPanel {
    private CourseManager manager;
    private JTable table;
    private DefaultTableModel model;

    public CoursePanel(CourseManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Title"}, 0);
        table = new JTable(model);
        refreshTable();

        JPanel form = new JPanel(new GridLayout(1, 3));
        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(addBtn);
        form.add(updateBtn);
        form.add(deleteBtn);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            String title = titleField.getText();
            manager.addCourse(new Course(id, title));
            refreshTable();
        });

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Course c = manager.getAllCourses().get(row);
                manager.updateCourse(c, titleField.getText());
                refreshTable();
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Course c = manager.getAllCourses().get(row);
                manager.deleteCourse(c);
                refreshTable();
            }
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Course c : manager.getAllCourses()) {
            model.addRow(new Object[]{c.getId(), c.getTitle()});
        }
    }
}
