/*
 * Course: SWE2410
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab4;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class EnergyDrainingFlower Purpose: Class representing a flower that drains energy from bees.
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class EnergyDrainingFlower extends Flower {
    private static final String DRAIN_FLOWER_PATH = "file:nightshade.jpg";
    private final ImageView imageView;
    private int drainAmount;

    /**
     * Constructor for the EnergyDrainingFlower class.
     * @param x The x-coordinate of the flower.
     * @param y The y-coordinate of the flower.
     */
    public EnergyDrainingFlower(int x, int y) {
        super(x, y, DRAIN_FLOWER_PATH);
        imageView = new ImageView(new Image(getImagePath()));
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(50);
        imageView.setLayoutX(x);
        imageView.setLayoutY(y);
        this.drainAmount = (int) (Math.random() * 9) + 1;
    }

    @Override
    public void interactWithBee(Bee bee) {
        bee.consumeEnergy(drainAmount);
        drainAmount = (int) (Math.random() * 9) + 1;
    }

    @Override
    public ImageView getImageView() {
        return imageView;
    }
}
