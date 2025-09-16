/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Nicholas Dickson
 * Created 2/20/2025
 */

package gardenlab5;

import gardenlab5.gardendecorator.Garden;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class RandomTargetMovement
 * Purpose: The decorator for random target movement
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025
 */
public class RandomTargetMovement extends BeeDecorator {
    private static final String BEE_IMAGE_PATH = "file:bee-3.jpg";
    private Flower targetFlower;

    /**
     * The constructor for random target movement decorator
     * @param decoratedBee the bee that will be decorated
     */
    public RandomTargetMovement(AbstractBee decoratedBee) {
        super(decoratedBee, BEE_IMAGE_PATH);
        selectTargetFlower();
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
            if (Math.sqrt(Math.pow(x - flower.getX(), 2) +
                    Math.pow(y - flower.getY(), 2)) < BEE_WIDTH) {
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
