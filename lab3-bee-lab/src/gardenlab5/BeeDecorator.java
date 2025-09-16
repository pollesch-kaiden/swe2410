/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Nicholas Dickson
 * Created 2/20/2025
 */

package gardenlab5;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class BeeDecorator
 * Purpose: The abstract class used to decorate an AbstractBee
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025
 */
public abstract class BeeDecorator extends AbstractBee {
    protected AbstractBee decoratedBee;

    /**
     * The constructor for BeeDecorator
     * @param decoratedBee the bee that will be decorated
     * @param imagePath the image path to decorate with
     */
    public BeeDecorator(AbstractBee decoratedBee, String imagePath){
        super(decoratedBee.x, decoratedBee.y,
                decoratedBee.energyLevel, imagePath, decoratedBee.theGarden);
        this.decoratedBee = decoratedBee;
    }

    /**
     * This method will define the movement behavior of a bee.
     * This can be changed by using the decorators.
     */
    public abstract void move();
}
