/*
 * Course: SWE2410
 * Spring 2025
 * Lab 5 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab5;

import javafx.scene.layout.Pane;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Bee Purpose: Abstract class representing a bee in the garden simulation.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public class Bee extends AbstractBee {
    private static final String BEE_IMAGE_PATH = "file:bee-2.jpg";
    /**
     * Constructor for the Bee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param theGarden The garden pane.
     */
    public Bee(int x, int y, int energyLevel, Pane theGarden) {
        super(x, y, energyLevel, BEE_IMAGE_PATH, theGarden);
    }

    @Override
    public void move() {
        System.out.println("Bee has no movement logic");
    }
}
