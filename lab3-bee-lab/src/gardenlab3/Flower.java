/*
 * Course: SWE2410
 * Spring 2025
 * Lab 3 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab3;

/**
 * Course: SWE2410 - 121
 * Spring 2025
 * Class Flower purpose: Abstract class representing a flower in the garden.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public abstract class Flower {
    private final int x;
    private final int y;
    private final String imagePath;

    /**
     * Constructor for the Flower class.
     * @param x The x-coordinate of the flower.
     * @param y The y-coordinate of the flower.
     * @param imagePath The image representing the flower.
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
    public abstract void interactWithBee(Bee bee);
    /**
     * Abstract method to update the flower's behavior.
     */
    public abstract void updateBehavior();

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public String getImagePath() {
        return imagePath;
    }
}
