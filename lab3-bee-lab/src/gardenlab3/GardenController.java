/*
 * Course: SWE2410
 * Spring 2025
 * Lab 3 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/6/2025
 */
package gardenlab3;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

import java.util.ArrayList;


/**
 * Course: SWE2410 - 121
 * Spring 2025
 * Class GardenController Purpose: This is the controller class for the garden simulation.
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/6/2025 11:22 AM
 */
public class GardenController {
    /**
     * The width of the garden window.
     */
    public static final int GARDEN_WIDTH = 1000;
    /**
     * The height of the garden window.
     */
    public static final int GARDEN_HEIGHT = 700;
    private static ArrayList<Bee> bees;
    private static ArrayList<Flower> flowers;

    @FXML
    private Pane theGarden;                 // capture the pane we are drawing on from JavaFX

    /**
     * This method is called when the scene is loaded.
     */
    @FXML
    public void initialize() {              // executed after scene is loaded but before any methods
        flowers = new ArrayList<>();
        bees = new ArrayList<>();
        //Add flower
        Flower nectarFlower1 = new NectarFlower(randomX(), randomY(), "file:daisy.jpg", 3);
        addFlower(nectarFlower1);
        Flower nectarFlower2 = new NectarFlower(randomX(), randomY(), "file:daisy.jpg", 3);
        addFlower(nectarFlower2);
        Flower nectarFlower3 = new NectarFlower(randomX(), randomY(), "file:daisy.jpg", 3);
        addFlower(nectarFlower3);
        //Add Bee 1
        Bee targetBee = new RandomTargetBee(randomX(), randomY(), 10, "file:bee-1.jpg");
        addBee(targetBee);



        //displayBees();
        theGarden.setFocusTraversable(true);
    }

    private void addFlower(Flower flower) {
        ImageView flowerImage = new ImageView(new Image(flower.getImagePath()));
        flowerImage.setPreserveRatio(true);
        flowerImage.setFitWidth(50.0);
        flowerImage.setLayoutX(flower.getX());
        flowerImage.setLayoutY(flower.getY());
        theGarden.getChildren().add(flowerImage);
        flowers.add(flower);
    }

    private void addBee(Bee bee) {
        bees.add(bee);
        theGarden.getChildren().add(bee.getVbox());
    }

    private int randomX() {
        return (int) (Math.random() * 950);
    }
    private int randomY() {
        return (int) (Math.random() * 650);
    }
    /**
     * This method is called when the random target bee is trying to get a flower at random.
     * @return A random flower from the list of flowers.
     */
    public static Flower getRandomFlower(){
        int random = (int) (Math.random() * flowers.size());
        return flowers.get(random);
    }

    public static ArrayList<Flower> getFlowers() {
        return flowers;
    }

    /**
     * This method is called when the user presses a button.
     * @param keyEvent the key clicked, if it is the right arrow, something will happen.
     */
    @FXML
    public void onKeyPressed(KeyEvent keyEvent) {
        if (keyEvent.getCode() == KeyCode.RIGHT) {
            for(Bee bee : bees) { //move all bees once
                bee.move();
            }
        }
    }
}
