import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    public static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;

        stage.setTitle("Bank App");
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("login.fxml")), 400, 350));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

