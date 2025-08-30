import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StudentPanel extends JPanel {
    private StudentManager manager;
    private JTable table;
    private DefaultTableModel model;

    public StudentPanel(StudentManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Name"}, 0);
        table = new JTable(model);
        refreshTable();

        JPanel form = new JPanel(new GridLayout(1, 3));
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(addBtn);
        form.add(updateBtn);
        form.add(deleteBtn);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            manager.addStudent(new Student(id, name));
            refreshTable();
        });

        updateBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Student s = manager.getAllStudents().get(row);
                manager.updateStudent(s, nameField.getText());
                refreshTable();
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                Student s = manager.getAllStudents().get(row);
                manager.deleteStudent(s);
                refreshTable();
            }
        });
    }

    private void refreshTable() {
        model.setRowCount(0);
        for (Student s : manager.getAllStudents()) {
            model.addRow(new Object[]{s.getId(), s.getName()});
        }
    }
}
