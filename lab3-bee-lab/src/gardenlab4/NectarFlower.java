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
 * Class NectarFlower Purpose: Class representing a flower that provides nectar to bees.
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/613/2025 11:22 AM
 */
public class NectarFlower extends Flower {
    private static final String NECTAR_FLOWER_PATH = "file:daisy.jpg";
    private int nectarAmount = 8;
    private final ImageView imageView;

    /**
     * Constructor for the NectarFlower class.
     * @param x The x-coordinate of the flower.
     * @param y The y-coordinate of the flower.
     */
    public NectarFlower(int x, int y) {
        super(x, y, NECTAR_FLOWER_PATH);
        imageView = new ImageView(new Image(getImagePath()));
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(50);
        imageView.setLayoutX(x);
        imageView.setLayoutY(y);
    }

    @Override
    public void interactWithBee(Bee bee) {
        bee.consumeEnergy(-nectarAmount);
    }



    @Override
    public ImageView getImageView() {
        return imageView;
    }
}
