import javax.swing.*;
import java.awt.*;


public class MainDashboard extends JFrame {

    public MainDashboard() {
        setTitle("Bank Management System");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.green);

        JLabel title = new JLabel("BANK SYSTEM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.MAGENTA);

        JButton btnLogin = new JButton("Login");
        JButton btnRegister = new JButton("CREATE AN ACCOUNT ");


        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegister.setFont(new Font("Arial", Font.BOLD, 14));

        btnLogin.addActionListener(e -> {
            new LoginForm().setVisible(true);
            dispose();
        });

        btnRegister.addActionListener(e -> {
            new RegistrationForm().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.add(title);
        panel.add(btnLogin);
        panel.add(btnRegister);

        add(panel);
    }

    public static void main(String[] args) {
        new MainDashboard().setVisible(true);
    }
}
