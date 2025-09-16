/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Main
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Main purpose: Runs the program
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class Main extends Application {

    public Main() {
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("coconuts.fxml"));
        primaryStage.setTitle("A Lonely Beach");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }
}
