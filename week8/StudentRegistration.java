package week8;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistration extends JFrame implements ActionListener {

    JTextField txtId, txtName, txtCourse, txtYear;
    JComboBox<String> deptBox;
    JRadioButton male, female, other;
    JCheckBox hostel;
    JTextArea output;
    JButton register, clear;
    ButtonGroup genderGroup;

    public StudentRegistration() {
        setTitle("Student Registration");
        setSize(500, 500);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(8, 2));

        panel.add(new JLabel("Student ID:"));
        txtId = new JTextField(); panel.add(txtId);

        panel.add(new JLabel("Full Name:"));
        txtName = new JTextField(); panel.add(txtName);

        panel.add(new JLabel("Course:"));
        txtCourse = new JTextField(); panel.add(txtCourse);

        panel.add(new JLabel("Year:"));
        txtYear = new JTextField(); panel.add(txtYear);

        panel.add(new JLabel("Department:"));
        deptBox = new JComboBox<>(new String[]{"IT","Business","Engineering","Science"});
        panel.add(deptBox);

        panel.add(new JLabel("Gender:"));
        JPanel gPanel = new JPanel();
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        other = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(male); genderGroup.add(female); genderGroup.add(other);
        gPanel.add(male); gPanel.add(female); gPanel.add(other);
        panel.add(gPanel);

        panel.add(new JLabel("Hostel:"));
        hostel = new JCheckBox("Required");
        panel.add(hostel);

        register = new JButton("Register");
        clear = new JButton("Clear");
        register.addActionListener(this);
        clear.addActionListener(this);

        panel.add(register);
        panel.add(clear);

        add(panel, BorderLayout.NORTH);

        output = new JTextArea();
        add(new JScrollPane(output), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == register) {

            if (txtId.getText().isEmpty() || txtName.getText().isEmpty() ||
                txtCourse.getText().isEmpty() || txtYear.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            String gender = male.isSelected() ? "Male" :
                            female.isSelected() ? "Female" :
                            other.isSelected() ? "Other" : "Not Selected";

            output.setText(
                "ID: " + txtId.getText() +
                "\nName: " + txtName.getText() +
                "\nCourse: " + txtCourse.getText() +
                "\nYear: " + txtYear.getText() +
                "\nDept: " + deptBox.getSelectedItem() +
                "\nGender: " + gender +
                "\nHostel: " + (hostel.isSelected() ? "Yes" : "No")
            );
        }

        if (e.getSource() == clear) {
            txtId.setText("");
            txtName.setText("");
            txtCourse.setText("");
            txtYear.setText("");
            genderGroup.clearSelection();
            hostel.setSelected(false);
            output.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentRegistration();
    }
}