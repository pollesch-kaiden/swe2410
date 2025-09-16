/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Kaiden Pollesch
 * Created 2/21/2025
 */
package gardenlab5;

import gardenlab5.gardendecorator.Garden;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.image.ImageView;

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
    private Pane theGarden;

    /**
     * This method is called when the scene is loaded.
     */
    @FXML
    public void initialize() {              // executed after scene is loaded but before any methods
        garden = new Garden(theGarden);
        for(AbstractBee bee : Garden.getBees()) {
            theGarden.getChildren().add(bee.getVbox());
        }
        for(Flower flower : Garden.getFlowers()) {
            theGarden.getChildren().add(flower.getImageView());
        }
        // Add static elements (trees, weeds, pond)
        for (ImageView tree : Garden.getTrees()) {
            if (!theGarden.getChildren().contains(tree)) {
                theGarden.getChildren().add(tree);
            }
        }
        for (ImageView weed : Garden.getWeeds()) {
            if (!theGarden.getChildren().contains(weed)) {
                theGarden.getChildren().add(weed);
            }
        }
        if (Garden.getPond() != null && !theGarden.getChildren().contains(Garden.getPond())) {
            theGarden.getChildren().add(Garden.getPond());
        }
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
