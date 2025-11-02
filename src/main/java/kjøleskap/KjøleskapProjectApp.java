package kjøleskap;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class KjøleskapProjectApp extends Application {

    public static void main(String[] args) {
        Application.launch(args);
    }

    @Override   
    public void start(Stage primaryStage) throws IOException {
        primaryStage.setTitle("MatKjøleskapApp");
        primaryStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/KjøleskapApp.fxml"))));
        primaryStage.show();
    }

}