import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class DashboardController {

    @FXML private Label balanceLabel;
    @FXML private TextField amountField;

    @FXML
    public void initialize() {
        updateBalance();
    }

    private void updateBalance() {
        balanceLabel.setText("Balance: $" + LoginController.account.getBalance());
    }

    @FXML
    private void depositAction() {
        double amount = Double.parseDouble(amountField.getText());
        LoginController.account.deposit(amount);
        updateBalance();
    }

    @FXML
    private void withdrawAction() {
        double amount = Double.parseDouble(amountField.getText());
        boolean success = LoginController.account.withdraw(amount);

        if (!success) {
            new Alert(Alert.AlertType.ERROR, "Not enough balance!").show();
        }

        updateBalance();
    }

    @FXML
    private void logoutAction() {
        SceneLoader.load("login.fxml", "Login");
    }
}

