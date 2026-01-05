import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(450, 350);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btnViewUsers = new JButton("View Users");
        JButton btnLogout = new JButton("Logout");

        btnViewUsers.addActionListener(e -> {
            area.setText("");
            for (User u : UserDatabase.users) {
                area.append("User: " + u.username +
                        " | Account: " + u.accountNumber +
                        " | Balance: $" + u.balance + "\n");
            }
        });

        btnLogout.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(btnViewUsers, BorderLayout.NORTH);
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        panel.add(btnLogout, BorderLayout.SOUTH);

        add(panel);
    }
}
