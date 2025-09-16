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
 * Class PatternMovement
 * Purpose: The decorator for pattern movement
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025
 */
public class PatternMovement extends BeeDecorator {
    private static final String BEE_IMAGE_PATH = "file:bee-1.jpg";
    private boolean up = true;
    private boolean left = true;

    /**
     * Constructor for pattern movement decorator
     * @param decoratedBee the bee that will be decorated
     */
    public PatternMovement(AbstractBee decoratedBee) {
        super(decoratedBee, BEE_IMAGE_PATH);
    }

    @Override
    public void move() {
        int oneHealthPoint = 1;
        consumeEnergy(oneHealthPoint);

        if(x == 0){
            if(left){
                if(up){
                    if(y == 0){
                        up = false;
                        setY(y + MOVE_DISTANCE);
                    } else {
                        setY(y - MOVE_DISTANCE);
                    }
                } else {
                    if(y == Garden.GARDEN_HEIGHT - BEE_WIDTH){
                        up = true;
                        setY(y - MOVE_DISTANCE);
                    } else {
                        setY(y + MOVE_DISTANCE);
                    }
                }
                left = false;
            } else {
                setX(x + MOVE_DISTANCE);
            }
        } else if(x == Garden.GARDEN_WIDTH - BEE_WIDTH){
            if(!left){
                if(up){
                    if(y == 0){
                        up = false;
                        setY(y + MOVE_DISTANCE);
                    } else {
                        setY(y - MOVE_DISTANCE);
                    }
                } else {
                    if(y == Garden.GARDEN_HEIGHT - BEE_WIDTH){
                        up = true;
                        setY(y - MOVE_DISTANCE);
                    } else {
                        setY(y + MOVE_DISTANCE);
                    }
                }
                left = true;
            } else {
                setX(x - MOVE_DISTANCE);
            }
        } else {
            if (left) {
                setX(x - MOVE_DISTANCE);
            } else {
                setX(x + MOVE_DISTANCE);
            }
        }
        for (Flower flower : Garden.getFlowers()) {
            if (Math.sqrt(Math.pow(x - flower.getX(), 2) +
                    Math.pow(y - flower.getY(), 2)) < BEE_WIDTH) {
                landOnFlower(flower);
                break;
            }
        }
    }
}
