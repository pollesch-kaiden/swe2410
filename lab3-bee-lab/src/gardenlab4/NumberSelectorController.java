/*
 * Course: SWE2410 - 121
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created 2/13/2025
 */
package gardenlab4;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Course: SWE2410 - 121
 * Spring 2025
 * Class numberSelectorController Purpose: To provide a controller for how many bees and how many flowers will be in the garden when the GUI first starts
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class NumberSelectorController {
    /**
     * The width of the garden window.
     */
    private static final int GARDEN_WIDTH = 1000;
    /**
     * The height of the garden window.
     */
    private static final int GARDEN_HEIGHT = 700;
    /**
     * The height of the garden window.
     */
    private static final int MAX_NUMBER_IMAGES = 100;
    private static int numBees;
    private static int numFlowers;

    @FXML
    private TextField desiredBees;
    @FXML
    private TextField desiredFlowers;
    @FXML
    private Button submitButton;
    @FXML
    private Label infoLabel;


    /**
     * This method ensures that only numbers are entered into the text field
     *
     * @param keyEvent the key that is pressed
     */
    public void ensureNumber(KeyEvent keyEvent) {
        String character = keyEvent.getCharacter();
        if (!character.matches("\\d")) {
            keyEvent.consume();
        }
    }

    /**
     * This method is called when the submit button is pressed
     *
     * @param actionEvent the action event
     */
    public void submitButtonPressed(ActionEvent actionEvent) {
        String beesText = desiredBees.getText();
        String flowersText = desiredFlowers.getText();
        int bees;
        int flowers;

        try {
            bees = Integer.parseInt(beesText);
            flowers = Integer.parseInt(flowersText);
            // Continue with the rest of your logic
            if (beesText.isEmpty() || flowersText.isEmpty()) {
                infoLabel.setText("Both fields must be filled");
                return;
            }

            if (bees < 0 || bees > MAX_NUMBER_IMAGES || flowers < 0 || flowers > MAX_NUMBER_IMAGES) {
                infoLabel.setText("Numbers must be between 0 and 100");
            } else {
                numBees = bees;
                numFlowers = flowers;
                infoLabel.setText("Valid input, loading garden with " + numBees + " bees and " + numFlowers + " flowers");

                try {
                    //Redirect to the garden
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("bee_simulator.fxml"));
                    Parent page = loader.load();
                    Stage stage = (Stage) desiredBees.getScene().getWindow();
                    stage.setScene(new Scene(page, GARDEN_WIDTH, GARDEN_HEIGHT));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (NumberFormatException e) {
            infoLabel.setText("Please enter only valid numbers\n Numbers must be between 0 and 100");
            return;
        }

        infoLabel.setText("Please enter valid numbers\n Numbers must be between 0 and 100");
    }
    public static int getNumBees() {
        return numBees;
    }

    public static int getNumFlowers() {
        return numFlowers;
    }
}
