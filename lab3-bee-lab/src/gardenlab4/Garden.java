/*
 * Course: SWE2410
 * Spring 2025
 * Lab 4 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */
package gardenlab4;

import javafx.scene.layout.Pane;

import java.util.ArrayList;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Garden Purpose: Class representing a garden containing bees and flowers.
 *
 * @author dicksonn & polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/13/2025 11:22 AM
 */
public class Garden {
    /**
     * The width of the garden window.
     */
    public static final int GARDEN_WIDTH = 1000;
    /**
     * The height of the garden window.
     */
    public static final int GARDEN_HEIGHT = 700;
    private static final int FULL_ENERGY = 100;
    private static final double FIFTY_PERCENT_CHANCE = 0.5;
    private static ArrayList<Bee> bees;
    private static ArrayList<Flower> flowers;
    /**
     * Constructor for the Garden class.
     * @param theGarden The garden pane.
     */
    public Garden(Pane theGarden) {
        bees = new ArrayList<>();
        flowers = new ArrayList<>();

        int numBees = NumberSelectorController.getNumBees();
        int numFlowers = NumberSelectorController.getNumFlowers();

        for (int i = 0; i < numFlowers; i++) {
            if (Math.random() < FIFTY_PERCENT_CHANCE) {
                flowers.add(new NectarFlower(randomX(), randomY()));
            } else {
                flowers.add(new EnergyDrainingFlower(randomX(), randomY()));
            }
        }

        for (int i = 0; i < numBees; i++) {
            if (Math.random() < FIFTY_PERCENT_CHANCE) {
                bees.add(new RandomTargetBee(randomX(), randomY(), FULL_ENERGY, theGarden));
            } else {
                bees.add(new PatternBee(randomX(), randomY(), FULL_ENERGY, theGarden));
            }
        }
    }

    /**
     * This method is called when the random target bee is trying to get a flower at random.
     * @return A random flower from the list of flowers, or null if there are no flowers.
     */
    public static Flower getRandomFlower(){
        if (flowers.isEmpty()) {
            return null;
        }
        int random = (int) (Math.random() * flowers.size());
        return flowers.get(random);
    }
    public static ArrayList<Flower> getFlowers() {
        return flowers;
    }
    public static ArrayList<Bee> getBees() {
        return bees;
    }

    private int randomX() {
        return (int) (Math.random() * 950);
    }
    private int randomY() {
        return (int) (Math.random() * 650);
    }

    /**
     * Adds a flower to the garden.
     * @param flower The flower to be added.
     */
    private void addFlower(Flower flower) {
        flowers.add(flower);
    }

    /**
     * Adds a bee to the garden.
     * @param bee The bee to be added.
     */
    private void addBee(Bee bee) {
        bees.add(bee);
    }

    /**
     * Updates the state of the garden, including the movement of bees and the behavior of flowers.
     */
    public void moveBees() {
        if (bees.isEmpty()) {
            System.out.println("All bees have died.");
            return;
        }
        try {
            for (Bee bee : bees) {
                bee.move();
            }
        } catch (Exception e) {
            System.out.println("A Bee has died.");
        }
    }
}
