/*
 * Course: SWE2410
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab4;

import javafx.scene.layout.Pane;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class PatternBee Purpose: Class representing a bee that moves in a specific pattern.
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public class PatternBee extends Bee {
    private static final String BEE_IMAGE_PATH = "file:bee-1.jpg";
    private boolean up = true;
    private boolean left = true;
    /**
     * Constructor for the PatternBee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param theGarden The garden pane.
     */
    public PatternBee(int x, int y, int energyLevel, Pane theGarden) {
        super(x, y, energyLevel, BEE_IMAGE_PATH, theGarden);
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
            if (Math.sqrt(Math.pow(x - flower.getX(), 2) + Math.pow(y - flower.getY(), 2)) < BEE_WIDTH) {
                landOnFlower(flower);
                break;
            }
        }
    }
}
