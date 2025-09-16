/*
 * Course: SWE2410
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab4;


import javafx.scene.layout.Pane;

/**
 * Course: SWE2410 - 121
 * Spring 2025
 * Class RandomTargetBee Purpose: Class representing a bee that randomly selects a target flower to move towards.
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class RandomTargetBee extends Bee {
    private static final String BEE_IMAGE_PATH = "file:bee-3.jpg";
    private Flower targetFlower;

    /**
     * Constructor for the RandomTargetBee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param theGarden The garden pane.
     */
    public RandomTargetBee(int x, int y, int energyLevel, Pane theGarden) {
        super(x, y, energyLevel, BEE_IMAGE_PATH, theGarden);
        selectTargetFlower(); //initializes targetFlower
    }

    @Override
    public void move() {
        int oneHealthPoint = 1;
        consumeEnergy(oneHealthPoint);

        if (targetFlower != null) {
            int xDiff = targetFlower.getX() - x;
            int yDiff = targetFlower.getY() - y;
            double factor = Math.sqrt(Math.sqrt(xDiff * xDiff + yDiff * yDiff) / MOVE_DISTANCE);
            if (xDiff != 0 && (int) factor != 0) {
                setX(x + xDiff / (int) factor);
            }
            if (yDiff != 0 && (int) factor != 0) {
                setY(y + yDiff / (int) factor);
            }
        }
        //if bee comes within a certain distance of any flowers, interact with flowers.
        //if bee interacts with target flower, selectTargetFlower()
        for (Flower flower : Garden.getFlowers()) {
            if (Math.sqrt(Math.pow(x - flower.getX(), 2) + Math.pow(y - flower.getY(), 2)) < BEE_WIDTH) {
                landOnFlower(flower);
                selectTargetFlower();
                break;
            }
        }
    }
    private void selectTargetFlower() {
        targetFlower = Garden.getRandomFlower();
    }
}
