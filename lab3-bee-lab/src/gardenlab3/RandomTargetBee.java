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
 * Class RandomTargetBee Purpose: Class representing a bee that randomly selects a target flower to move towards.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public class RandomTargetBee extends Bee {
    private Flower targetFlower;

    /**
     * Constructor for the RandomTargetBee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param imagePath The image representing the bee.
     */
    public RandomTargetBee(int x, int y, int energyLevel, String imagePath) {
        super(x, y, energyLevel, imagePath);
        selectTargetFlower(); //initializes targetFlower
    }

    @Override
    public void move() {
        int xDiff = targetFlower.getX() - x;
        int yDiff = targetFlower.getY() - y;
        double factor = Math.sqrt(Math.sqrt(xDiff * xDiff + yDiff * yDiff) / MOVE_DISTANCE);
        if (xDiff != 0) {
            setX(x + xDiff / (int) factor);
        }
        if (yDiff != 0) {
            setY(y + yDiff / (int) factor);
        }
        //if bee comes within a certain distance of any flowers, interact with flowers.
        //if bee interacts with target flower, selectTargetFlower()
        for (Flower flower : GardenController.getFlowers()) {
            if (Math.abs(x - flower.getX()) < 10 && Math.abs(y - flower.getY()) < 10) {
                landOnFlower(flower);
                selectTargetFlower();
                break;
            }
        }
    }
    private void selectTargetFlower() {
        targetFlower = GardenController.getRandomFlower();
    }
}
