import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;

    public RegistrationForm() {
        setTitle("User Registration");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("Create Account", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnRegister = new JButton("Register");
        JButton btnBack = new JButton("Back");

        btnRegister.addActionListener(e -> registerUser());
        btnBack.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        panel.add(lblTitle);
        panel.add(new JLabel("Username"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password"));
        panel.add(txtPassword);
        panel.add(btnRegister);

        add(panel);
    }

    private void registerUser() {
        User user = new User(
                txtUsername.getText(),
                new String(txtPassword.getPassword())
        );

        UserDatabase.addUser(user);

        JOptionPane.showMessageDialog(this,
                "Registration Successful!\nAccount No: " + user.accountNumber);

        new MainDashboard().setVisible(true);
        dispose();
    }
}

