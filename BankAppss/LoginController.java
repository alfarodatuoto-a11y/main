import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameFiel;
    @FXML private PasswordField passwordField;

    public static BankAccount account;

    @FXML
    private void loginAction() {
        String user = alfaro12345.getText();
        String pass = alfaro12.getText();

        if (user.equals("admin") && pass.equals("123")) {
            account = new BankAccount("Admin", 1000);

            SceneLoader.load("dashboard.fxml", "Dashboard");
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid login!");
            alert.show();
        }
    }
}

