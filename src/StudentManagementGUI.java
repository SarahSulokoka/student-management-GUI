import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(600,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,2));

        JLabel nameLabel = new JLabel("Student Name:");
        JTextField nameField = new JTextField();

        JLabel courseLabel = new JLabel("Course:");
        String[] courses = {"Programming","Database","Web Development"};
        JComboBox<String> courseBox = new JComboBox<>(courses);

        JLabel gradeLabel = new JLabel("Grade:");
        JTextField gradeField = new JTextField();

        JButton addButton = new JButton("Add Student");

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Course");
        model.addColumn("Grade");

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        addButton.addActionListener(e -> {

            String name = nameField.getText();
            String course = (String) courseBox.getSelectedItem();
            String grade = gradeField.getText();

            if(name.isEmpty() || grade.isEmpty()){
                JOptionPane.showMessageDialog(frame,"Please enter all fields");
                return;
            }

            model.addRow(new Object[]{name,course,grade});

            nameField.setText("");
            gradeField.setText("");
        });

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(courseLabel);
        panel.add(courseBox);
        panel.add(gradeLabel);
        panel.add(gradeField);
        panel.add(addButton);

        frame.add(panel,BorderLayout.NORTH);
        frame.add(scrollPane,BorderLayout.CENTER);

        frame.setVisible(true);
    }
}