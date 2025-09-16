/*
 * Course: SWE2410
 * Spring 2025
 * Lab 3 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab3;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class NectarFlower Purpose: Class representing a flower that provides nectar to bees.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public class NectarFlower extends Flower {
    private int nectarAmount;

    /**
     * Constructor for the NectarFlower class.
     * @param x The x-coordinate of the flower.
     * @param y The y-coordinate of the flower.
     * @param imagePath The image representing the flower.
     * @param nectarAmount The amount of nectar the flower provides to bees.
     */
    public NectarFlower(int x, int y, String imagePath, int nectarAmount) {
        super(x, y, imagePath);
        this.nectarAmount = nectarAmount;
    }

    @Override
    public void interactWithBee(Bee bee) {
        bee.consumeEnergy(-nectarAmount);
    }

    @Override
    public void updateBehavior() {
        //Implement logic to update flower behavior
        if (nectarAmount < 10) {
            nectarAmount++;
        }
    }
}
