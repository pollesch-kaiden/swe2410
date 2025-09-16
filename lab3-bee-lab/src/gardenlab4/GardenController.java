/*
 * Course: SWE2410
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab4;

import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class GardenController Purpose: This is the controller class for the garden simulation.
 *
 * @author polleschk @ dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class GardenController {
    private Garden garden;

    @FXML
    private Pane theGarden;                 // capture the pane we are drawing on from JavaFX

    /**
     * This method is called when the scene is loaded.
     */
    @FXML
    public void initialize() {              // executed after scene is loaded but before any methods
        //Add flower
        garden = new Garden(theGarden);
        for(Bee bee : Garden.getBees()) {
            theGarden.getChildren().add(bee.getVbox());
        }
        for(Flower flower : Garden.getFlowers()) {
            theGarden.getChildren().add(flower.getImageView());
        }
        //displayBees();
        theGarden.setFocusTraversable(true);
    }


    /**
     * This method is called when the user presses a button.
     * @param keyEvent the key clicked, if it is the right arrow, something will happen.
     */
    @FXML
    public void onKeyPressed(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.RIGHT) {
            garden.moveBees();
        }
    }
}
