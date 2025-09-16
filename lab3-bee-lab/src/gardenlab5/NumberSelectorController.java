/*
 * Course: SWE2410 - 121
 * Spring 2025
 * Lab 5 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created 2/13/2025
 */
package gardenlab5;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Course: SWE2410 - 121
 * Spring 2025
 * Class numberSelectorController Purpose: To provide a controller for how many bees
 *              and how many flowers will be in the garden when the GUI first starts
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
    private static final int MAX_NUMBER_WEEDS = 50;
    private static final int MAX_NUMBER_TREES = 15;
    private static int numBees;
    private static int numFlowers;
    private static int numWeeds;
    private static int numTrees;
    private static boolean hasPond;

    @FXML
    private TextField desiredBees;
    @FXML
    private TextField desiredFlowers;
    @FXML
    private TextField desiredWeeds;
    @FXML
    private TextField desiredTrees;
    @FXML
    private MenuButton pondMenuButton;
    @FXML
    private Button submitButton;
    @FXML
    private Label infoLabel;

    @FXML
    private void handlePondSelection(ActionEvent event) {
        MenuItem selectedItem = (MenuItem) event.getSource();
        pondMenuButton.setText(selectedItem.getText());
        hasPond = selectedItem.getText().equals("Yes");
    }

    /**
     * This method is called when the submit button is pressed
     */
    public void submitButtonPressed() {
        String beesText = desiredBees.getText();
        String flowersText = desiredFlowers.getText();
        String weedsText = desiredWeeds.getText();
        String treesText = desiredTrees.getText();
        int bees;
        int flowers;
        int weeds;
        int trees;

        try {
            bees = Integer.parseInt(beesText);
            flowers = Integer.parseInt(flowersText);
            weeds = Integer.parseInt(weedsText);
            trees = Integer.parseInt(treesText);
            if (Objects.equals(pondMenuButton.getText(), "Select Pond")) {
                infoLabel.setText("Please select a pond option");
                return;
            }

            if (bees < 0 || bees > MAX_NUMBER_IMAGES || flowers < 0 || flowers > MAX_NUMBER_IMAGES ||
                    weeds < 0 || weeds > MAX_NUMBER_WEEDS || trees < 0 || trees > MAX_NUMBER_TREES) {
                infoLabel.setText("Numbers must within valid ranges");
            } else {
                numBees = bees;
                numFlowers = flowers;
                numWeeds = weeds;
                numTrees = trees;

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
            infoLabel.setText("All fields must be filled\n Numbers must be within valid ranges");
        }
    }

    public static int getNumBees() {
        return numBees;
    }

    public static int getNumFlowers() {
        return numFlowers;
    }

    public static int getNumWeeds() {
        return numWeeds;
    }

    public static int getNumTrees() {
        return numTrees;
    }

    public static boolean hasPond() {
        return hasPond;
    }
}
