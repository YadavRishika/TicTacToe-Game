import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class TodoListApp extends JFrame {
    private JTextField taskField;
    private JButton addButton, deleteButton, markDoneButton;
    private JTable table;
    private DefaultTableModel model;

    public TodoListApp() {
        setTitle("To-Do List Manager");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("To-Do List Manager", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel();
        taskField = new JTextField(20);
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");
        markDoneButton = new JButton("Mark as Done");
        inputPanel.add(taskField);
        inputPanel.add(addButton);
        inputPanel.add(markDoneButton);
        inputPanel.add(deleteButton);
        add(inputPanel, BorderLayout.SOUTH);

        model = new DefaultTableModel(new String[]{"Task", "Status"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        addButton.addActionListener(e -> {
            String task = taskField.getText();
            if (!task.isEmpty()) {
                model.addRow(new Object[]{task, "Pending"});
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a task first!");
            }
        });

        markDoneButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1)
                model.setValueAt("Completed", selectedRow, 1);
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow != -1)
                model.removeRow(selectedRow);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TodoListApp().setVisible(true));
    }
}
