/*
 * Course: SWE2410-121
 * Spring 2025
 * Presentation Lab
 * Name: Kaiden Pollesch
 * Created 5/1/2025
 */
package ChainOfResponsibility;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;


/**
 * Course: SWE2410-121
 * Spring 2025
 * Class MainApp Purpose: Launch the MSOE GUI
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 5/1/2025 4:20 PM
 */

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("MSOEGUI.fxml")));
        primaryStage.setTitle("Access Control System");
        primaryStage.setScene(new Scene(root, 1000, 800));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}