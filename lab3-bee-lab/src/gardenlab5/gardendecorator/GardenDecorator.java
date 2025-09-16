/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Lab 5
 * Name: Kaiden Pollesch
 * Created 2/20/2025
 */
package gardenlab5.gardendecorator;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class GardenDecorator Purpose: The class that decorates the garden class itself
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025 11:55 PM
 */
public abstract class GardenDecorator implements GardenInterface {
    protected GardenInterface decoratedGarden;

    /**
     * Constructor for the GardenDecorator class
     * @param decoratedGarden the garden to be decorated
     */
    public GardenDecorator(GardenInterface decoratedGarden) {
        this.decoratedGarden = decoratedGarden;
    }

    @Override
    public void decorate() {
        decoratedGarden.decorate();
    }
}