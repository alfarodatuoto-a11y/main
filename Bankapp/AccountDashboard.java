

import javax.swing.*;
import java.awt.*;

public class AccountDashboard extends JFrame {

    User user;
    JLabel lblBalance;

    public AccountDashboard(User user) {
        this.user = user;

        setTitle("User Dashboard");
        setSize(450, 350);
        setLocationRelativeTo(null);

        JLabel lblWelcome = new JLabel("Welcome, " + user.username);
        JLabel lblAccount = new JLabel("Account No: " + user.accountNumber);
        lblBalance = new JLabel("Balance: $" + user.balance);

        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnHistory = new JButton("View History");
        JButton btnTransfer = new JButton("Bank Transfer");
        JButton btnLogout = new JButton("Logout");

        btnDeposit.addActionListener(e -> deposit());
        btnWithdraw.addActionListener(e -> withdraw());
        btnHistory.addActionListener(e -> showHistory());

        btnTransfer.addActionListener(e -> transfer());

        btnLogout.addActionListener(e -> {
            new MainDashboard().setVisible(true);
            dispose();
        });

        JPanel panel = new JPanel(new GridLayout(8, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        panel.add(lblWelcome);
        panel.add(lblAccount);
        panel.add(lblBalance);
        panel.add(btnDeposit);
        panel.add(btnWithdraw);
        panel.add(btnHistory);
        panel.add(btnTransfer);
        panel.add(btnLogout);

        add(panel);
    }

    private void deposit() {
        String input = JOptionPane.showInputDialog(this, "Enter amount:");
        if (input != null) {
            try {
                double amt = Double.parseDouble(input);
                user.balance += amt;

                user.transactions.add("Deposited: $" + amt);

                lblBalance.setText("Balance: $" + user.balance);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount");
            }
        }
    }


    private void withdraw() {
        String input = JOptionPane.showInputDialog(this, "Enter amount:");
        if (input != null) {
            try {
                double amt = Double.parseDouble(input);

                if (amt <= user.balance) {
                    user.balance -= amt;

                    user.transactions.add("Withdrawn: $" + amt);

                    lblBalance.setText("Balance: $" + user.balance);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid amount");
            }
        }
    }

    private void showHistory() {
        if (user.transactions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No transactions yet.");
            return;
        }

        JTextArea textArea = new JTextArea(15, 30);
        textArea.setEditable(false);

        for (String t : user.transactions) {
            textArea.append(t + "\n");
        }

        JScrollPane scrollPane = new JScrollPane(textArea);

        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Transaction History",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void transfer() {
        JTextField accountField = new JTextField();
        JTextField amountField = new JTextField();

        Object[] message = {
                "Receiver Account No:", accountField,
                "Amount:", amountField
        };

        int option = JOptionPane.showConfirmDialog(
                this,
                message,
                "Bank Transfer",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (option == JOptionPane.OK_OPTION) {
            try {
                String receiverAccount = accountField.getText();
                double amount = Double.parseDouble(amountField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this, "Invalid amount");
                    return;
                }

                if (amount > user.balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient balance");
                    return;
                }

                // Deduct from current user
                user.balance -= amount;
                lblBalance.setText("Balance: $" + user.balance);

                JOptionPane.showMessageDialog(
                        this,
                        "Transfer successful to Account: " + receiverAccount
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount");
            }
        }
    }

}