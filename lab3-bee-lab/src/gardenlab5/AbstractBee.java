/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Nicholas Dickson
 * Created 2/20/2025
 */

package gardenlab5;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import gardenlab5.gardendecorator.Garden;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class AbstractBee
 * Purpose: Defines attributes and methods that all bees will have
 *
 * @author dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025
 */

public abstract class AbstractBee {
    /**
     * The width of a bee image
     */
    public static final int BEE_WIDTH = 50;
    protected static final int MOVE_DISTANCE = 25;
    protected static final int BEE_MAX_ENERGY = 100;
    protected int energyLevel;
    protected int x;
    protected int y;
    protected EnergyDisplay energyDisplay;
    protected final VBox vbox;
    protected final Pane theGarden;
    protected String imagePath;

    /**
     * Constructor for the Bee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param imagePath The image representing the bee.
     * @param theGarden The garden pane.
     */
    public AbstractBee(int x, int y, int energyLevel, String imagePath, Pane theGarden) {
        this.x = x;
        this.y = y;
        this.energyLevel = energyLevel;
        this.imagePath = imagePath;
        vbox = setupVBox(imagePath);
        this.theGarden = theGarden;
    }

    /**
     * This method is only called from the constructor and creates the VBox for the bee,
     * which contains the image, label, and health bar.
     * @param imagePath the path to the bee image.
     * @return The new VBox.
     */
    private VBox setupVBox(String imagePath){
        ImageView beeImage = new ImageView(new Image(imagePath));
        beeImage.setPreserveRatio(true);
        beeImage.setFitWidth(AbstractBee.BEE_WIDTH);
        energyDisplay = new EnergyDisplay(this);
        energyDisplay.getEnergyLabel().setStyle("-fx-text-fill: blue;");

        VBox beeImageBox = new VBox();
        beeImageBox.getChildren().addAll(beeImage,
                energyDisplay.getEnergyLabel(), energyDisplay.getEnergyBar());
        beeImageBox.setLayoutX(x);
        beeImageBox.setLayoutY(y);
        return beeImageBox;
    }

    /**
     * Abstract method to be implemented by subclasses for bee movement.
     */
    public abstract void move();

    /**
     * The method for how much energy the bee will lose, from flower and moving.
     * @param amount The amount of energy the bee looses.
     */
    public void consumeEnergy(int amount) {
        energyLevel -= amount;
        if (energyLevel <= 0) {
            die();
        } else {
            energyLevel = Math.min(energyLevel, BEE_MAX_ENERGY);
            energyDisplay.updateDisplay();
        }
    }

    /**
     * Abstract method to be implemented by subclasses for bee interaction with flowers.
     * @param flower The flower the bee interacts with.
     */
    public void landOnFlower(Flower flower) {
        flower.interactWithBee(this);
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public VBox getVbox(){
        return vbox;
    }

    /**
     * This method is only called from the constructor and creates the VBox for the bee,
     * which contains the image, label, and health bar.
     * @param x the path to the bee image.
     */
    public void setX(int x){
        this.x = x;
        fixPosition();
        this.vbox.setLayoutX(this.x);
    }

    /**
     * This method is only called from the constructor and creates the VBox for the bee,
     * which contains the image, label, and health bar.
     * @param y the path to the bee image.
     */
    public void setY(int y){
        this.y = y;
        fixPosition();
        this.vbox.setLayoutY(this.y);
    }

    protected void fixPosition(){
        x = Math.max(0, Math.min(x, Garden.GARDEN_WIDTH - AbstractBee.BEE_WIDTH));
        y = Math.max(0, Math.min(y, Garden.GARDEN_HEIGHT - AbstractBee.BEE_WIDTH));
    }

    /**
     * Method to handle the bee's death.
     */
    protected void die() {
        // Remove the bee's VBox from the scene
        theGarden.getChildren().remove(vbox);
        // Remove the bee from the bee list
        Garden.getBees().remove(this);
    }
}
