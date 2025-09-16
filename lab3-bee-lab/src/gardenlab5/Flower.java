/*
 * Course: SWE2410
 * Spring 2025
 * Lab 5 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab5;

import javafx.scene.image.ImageView;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Flower Purpose: Abstract class representing a flower in the garden.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public abstract class Flower {
    private final int x;
    private final int y;
    private final String imagePath;

    /**
     * Constructor for the Flower class.
     * @param x The x-coordinate of the flower.
     * @param y The y-coordinate of the flower.
     * @param imagePath The path to the flower's image.
     */
    public Flower(int x, int y, String imagePath) {
        this.x = x;
        this.y = y;
        this.imagePath = imagePath;
    }

    /**
     * Abstract method to interact with a bee.
     * @param bee The bee interacting with the flower.
     */
    public abstract void interactWithBee(AbstractBee bee);

    /**
     * Abstract method to get the image view of the flower.
     * @return The image view of the flower.
     */
    public abstract ImageView getImageView();

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public String getImagePath() {
        return this.imagePath;
    }
}
