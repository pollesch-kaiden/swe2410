/*
 * Course: SWE2410
 * Spring 2025
 * Lab 3 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab3;

import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Bee Purpose: Abstract class representing a bee in the garden simulation.
 *
 * @author polleschk & dicksonn
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public abstract class Bee {
    protected static final int MOVE_DISTANCE = 25;
    protected int energyLevel;
    protected int x;
    protected int y;
    private final VBox vbox;
    /**
     * Constructor for the Bee class.
     * @param x The initial x-coordinate of the bee.
     * @param y The initial y-coordinate of the bee.
     * @param energyLevel The initial energy level of the bee.
     * @param imagePath The image representing the bee.
     */
    public Bee(int x, int y, int energyLevel, String imagePath) {
        this.x = x;
        this.y = y;
        this.energyLevel = energyLevel;
        vbox = setupVBox(imagePath);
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
        beeImage.setFitWidth(50.0);
        Label healthLabel = new Label();
        healthLabel.setStyle("-fx-text-fill: blue;");
        healthLabel.setText(Integer.toString(this.energyLevel));

        ProgressBar healthBar = new ProgressBar();
        healthBar.setProgress(this.energyLevel / 100.0);

        VBox beeImageBox = new VBox();
        beeImageBox.getChildren().addAll(beeImage, healthLabel, healthBar);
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
        this.vbox.setLayoutX(x);
    }
    /**
     * This method is only called from the constructor and creates the VBox for the bee,
     * which contains the image, label, and health bar.
     * @param y the path to the bee image.
     */
    public void setY(int y){
        this.y = y;
        this.vbox.setLayoutY(y);
    }
    protected void fixPosition(){
        x = Math.max(0, Math.min(x, GardenController.GARDEN_WIDTH - 10));
        y = Math.max(0, Math.min(y, GardenController.GARDEN_HEIGHT - 10));
    }

}
