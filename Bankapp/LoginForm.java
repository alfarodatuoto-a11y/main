import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;

    public LoginForm() {
        setTitle("Login");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JLabel lblTitle = new JLabel("Login Account", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("Login");
        JButton btnBack = new JButton("Back");

        btnLogin.addActionListener(e -> login());
        btnBack.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        panel.add(lblTitle);
        panel.add(new JLabel("Username"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password"));
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnBack);

        add(panel);
    }

    private void login() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        if (user.equals("admin") && pass.equals("admin123")) {
            new AdminDashboard().setVisible(true);
            dispose();
        } else {
            User u = UserDatabase.authenticate(user, pass);
            if (u != null) {
                new AccountDashboard(u).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials");
            }
        }
    }
}