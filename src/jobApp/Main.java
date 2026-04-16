package jobApp;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application{
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent p = FXMLLoader.load(getClass().getResource("Rejestration.fxml"));
        
        Scene s = new Scene(p);
        primaryStage.setScene(s);
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
