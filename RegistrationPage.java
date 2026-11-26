
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationPage extends JFrame {

    JTextField nameField, emailField, phoneField, usernameField;
    JPasswordField passwordField, confirmPasswordField;
    JComboBox<String> genderBox, courseBox;
    JCheckBox termsCheck;

    Color primary = new Color(35, 65, 120);
    Color background = new Color(240, 244, 250);

    RegistrationPage() {

        setTitle("Professional Registration Form");
        setSize(750, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(background);

        // TOP STUDENT DETAILS
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(primary);
        header.setBorder(new EmptyBorder(15, 25, 15, 25));

        JLabel studentTitle = new JLabel(
            "STUDENT INFORMATION",
            JLabel.CENTER
        );
        studentTitle.setForeground(Color.WHITE);
        studentTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JLabel details = new JLabel(
            "<html><center>" +
            "Name : Pranita Mothabhau Pagar &nbsp;&nbsp; " +
            "Roll No : IT2368<br>" +
            "Div : C &nbsp;&nbsp;&nbsp;&nbsp; Class : SY-IT" +
            "</center></html>",
            JLabel.CENTER
        );
        details.setForeground(Color.WHITE);
        details.setFont(new Font("Arial", Font.PLAIN, 14));

        header.add(studentTitle);
        header.add(details);

        // FORM PANEL
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 225, 235), 1, true),
            new EmptyBorder(25, 45, 25, 45)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(9, 10, 9, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(primary);

        JLabel subtitle = new JLabel(
            "Please fill in the details to register"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(title, gbc);

        gbc.gridy = 1;
        form.add(subtitle, gbc);

        gbc.gridwidth = 1;

        // INPUT FIELDS
        nameField = new JTextField(20);
        emailField = new JTextField(20);
        phoneField = new JTextField(20);
        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        confirmPasswordField = new JPasswordField(20);

        genderBox = new JComboBox<>(
            new String[]{"Select Gender", "Male", "Female", "Other"}
        );

        courseBox = new JComboBox<>(
            new String[]{"Select Course", "Computer Engineering",
                         "Information Technology", "Mechanical",
                         "Civil", "Electrical"}
        );

        addField(form, gbc, "Full Name", nameField, 2);
        addField(form, gbc, "Email Address", emailField, 3);
        addField(form, gbc, "Phone Number", phoneField, 4);
        addField(form, gbc, "Username", usernameField, 5);
        addField(form, gbc, "Password", passwordField, 6);
        addField(form, gbc, "Confirm Password", confirmPasswordField, 7);
        addField(form, gbc, "Gender", genderBox, 8);
        addField(form, gbc, "Course", courseBox, 9);

        termsCheck = new JCheckBox(
            "I agree to the Terms and Conditions"
        );
        termsCheck.setBackground(Color.WHITE);
        termsCheck.setFont(new Font("Arial", Font.PLAIN, 13));

        gbc.gridx = 0;
        gbc.gridy = 10;
        gbc.gridwidth = 2;
        form.add(termsCheck, gbc);

        // BUTTONS
        JButton registerButton = new JButton("REGISTER");
        JButton resetButton = new JButton("RESET");

        styleButton(registerButton, primary);
        styleButton(resetButton, new Color(100, 110, 125));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(registerButton);
        buttonPanel.add(resetButton);

        gbc.gridy = 11;
        gbc.gridwidth = 2;
        form.add(buttonPanel, gbc);

        // FOOTER
        JLabel footer = new JLabel(
            " 2026 Student Registration System",
            JLabel.CENTER
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setBorder(new EmptyBorder(10, 0, 10, 0));

        // BUTTON ACTIONS
        registerButton.addActionListener(e -> registerUser());

        resetButton.addActionListener(e -> resetForm());

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(form, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    void addField(JPanel panel, GridBagConstraints gbc,
                  String label, JComponent field, int row) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setForeground(new Color(55, 65, 85));

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(260, 35));

        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setPreferredSize(new Dimension(140, 40));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 15, 8, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    void registerUser() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String username = usernameField.getText().trim();

        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmPasswordField.getPassword());

        if (name.isEmpty() || email.isEmpty() ||
            phone.isEmpty() || username.isEmpty() ||
            password.isEmpty() || confirm.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all the fields!",
                "Validation Error", JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            JOptionPane.showMessageDialog(this, "Enter a valid email address!");
            return;
        }

        if (!phone.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(this, "Enter a valid 10-digit phone number!");
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password must contain at least 6 characters!");
            return;
        }

        if (genderBox.getSelectedIndex() == 0 ||
            courseBox.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Please select Gender and Course!");
            return;
        }

        if (!termsCheck.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please accept Terms and Conditions!");
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Registration Successful!\n\nWelcome, " + name +
            "\nUsername: " + username,
            "Success",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    void resetForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        usernameField.setText("");
        passwordField.setText("");
        confirmPasswordField.setText("");
        genderBox.setSelectedIndex(0);
        courseBox.setSelectedIndex(0);
        termsCheck.setSelected(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegistrationPage());
    }
}
