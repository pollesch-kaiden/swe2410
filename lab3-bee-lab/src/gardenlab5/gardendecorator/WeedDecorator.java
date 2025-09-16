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
 * Class WeedDecorator Purpose: The weed decorator to decorate the garden with weeds
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025 11:55 PM
 */
public class WeedDecorator extends GardenDecorator {
    private static final String WEED_IMAGE_PATH = "file:weeds.png";
    private static final int WEED_WIDTH = 50;
    private final int numWeeds;
    private final Pane gardenPane;

    /**
     * Constructor for the GardenDecorator class
     *
     * @param decoratedGarden the garden to be decorated
     * @param numWeeds the number of weeds to add
     * @param gardenPane the pane to add the weeds to
     */
    public WeedDecorator(GardenInterface decoratedGarden, int numWeeds, Pane gardenPane) {
        super(decoratedGarden);
        this.numWeeds = numWeeds;
        this.gardenPane = gardenPane;
    }

    @Override
    public void decorate() {
        super.decorate();
        Image weedImage = new Image(WEED_IMAGE_PATH);
        for (int i = 0; i < numWeeds; i++) {
            ImageView weedView = new ImageView(weedImage);
            weedView.setPreserveRatio(true);
            weedView.setFitWidth(WEED_WIDTH);
            weedView.setLayoutX(randomX());
            weedView.setLayoutY(randomY());
            Garden.getWeeds().add(weedView);
            gardenPane.getChildren().add(weedView);
        }
    }

    private int randomX() {
        return (int) (Math.random() * (Garden.GARDEN_WIDTH - WEED_WIDTH));
    }

    private int randomY() {
        return (int) (Math.random() * (Garden.GARDEN_HEIGHT - WEED_WIDTH));
    }
}