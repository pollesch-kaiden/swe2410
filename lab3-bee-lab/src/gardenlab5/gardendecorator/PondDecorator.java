/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Kaiden Pollesch
 * Created 2/21/2025
 */
package gardenlab5.gardendecorator;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class PondDecorator Purpose: The PondDecorator class is to decorate the garden
 *                              with the pond if the user chooses
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/21/2025 12:00 AM
 */
public class PondDecorator extends GardenDecorator {
    private static final String POND_IMAGE_PATH = "file:Pond.png";
    private static final int POND_WIDTH = 100;
    private final Pane gardenPane;

    /**
     * Constructor for the GardenDecorator class
     * @param decoratedGarden the garden to be decorated
     * @param gardenPane the pane to add the pond to
     */
    public PondDecorator(GardenInterface decoratedGarden, Pane gardenPane) {
        super(decoratedGarden);
        this.gardenPane = gardenPane;
    }

    @Override
    public void decorate() {
        super.decorate();
        Image pondImage = new Image(POND_IMAGE_PATH);
        ImageView pondView = new ImageView(pondImage);
        pondView.setPreserveRatio(true);
        pondView.setFitWidth(POND_WIDTH);
        pondView.setLayoutX(randomX());
        pondView.setLayoutY(randomY());
        Garden.setPond(pondView);
        gardenPane.getChildren().add(pondView);
    }

    private int randomX() {
        return (int) (Math.random() * (Garden.GARDEN_WIDTH - POND_WIDTH));
    }

    private int randomY() {
        return (int) (Math.random() * (Garden.GARDEN_HEIGHT - POND_WIDTH));
    }
}