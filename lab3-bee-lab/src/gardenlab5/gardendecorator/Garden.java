/*
 * Course: SWE2410
 * Spring 2025
 * Lab 5 - Bee Lab
 * Name: Kaiden Pollesch & Nicholas Dickson
 * Created: 2/13/2025
 */

package gardenlab5.gardendecorator;

import gardenlab5.AbstractBee;
import gardenlab5.Bee;
import gardenlab5.Flower;
import gardenlab5.NumberSelectorController;
import gardenlab5.NectarFlower;
import gardenlab5.EnergyDrainingFlower;
import gardenlab5.RandomTargetMovement;
import gardenlab5.PatternMovement;
import javafx.scene.layout.Pane;
import javafx.scene.image.ImageView;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;


/**
 * Course: SWE2410-121
 * Spring 2025
 * Class Garden Purpose: Class representing a garden containing bees and flowers.
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/21/2025 12:00 AM
 */
public class Garden implements GardenInterface {
    /**
     * The width and height of the garden.
     */
    public static final int GARDEN_WIDTH = 1000;
    /**
     * The height of the garden.
     */
    public static final int GARDEN_HEIGHT = 700;
    private static final int FULL_ENERGY = 100;
    private static final double FIFTY_PERCENT_CHANCE = 0.5;
    private static ArrayList<AbstractBee> bees;
    private static ArrayList<Flower> flowers;
    private static ArrayList<ImageView> trees;
    private static ArrayList<ImageView> weeds;
    private static ImageView pond;

    /**
     * Constructor for the Garden class.
     * @param theGarden The garden pane.
     */
    public Garden(Pane theGarden) {
        bees = new ArrayList<>();
        flowers = new ArrayList<>();
        trees = new ArrayList<>();
        weeds = new ArrayList<>();

        int numBees = NumberSelectorController.getNumBees();
        int numFlowers = NumberSelectorController.getNumFlowers();
        int numTrees = NumberSelectorController.getNumTrees();
        int numWeeds = NumberSelectorController.getNumWeeds();
        boolean hasPond = NumberSelectorController.hasPond();

        for (int i = 0; i < numFlowers; i++) {
            if (Math.random() < FIFTY_PERCENT_CHANCE) {
                flowers.add(new NectarFlower(randomX(), randomY()));
            } else {
                flowers.add(new EnergyDrainingFlower(randomX(), randomY()));
            }
        }

        for (int i = 0; i < numBees; i++) {
            AbstractBee bee = new Bee(randomX(), randomY(), FULL_ENERGY, theGarden);
            if (Math.random() < FIFTY_PERCENT_CHANCE) {
                bee = new RandomTargetMovement(bee);
            } else {
                bee = new PatternMovement(bee);
            }
            bees.add(bee);
        }

        GardenInterface decoratedGarden = this;
        if (numTrees > 0) {
            //Decorate the garden with trees if the user chooses, with chosen quantity
            decoratedGarden = new TreeDecorator(decoratedGarden, numTrees, theGarden);
        }
        if (numWeeds > 0) {
            //Decorate the garden with weeds if the user chooses, with chosen quantity
            decoratedGarden = new WeedDecorator(decoratedGarden, numWeeds, theGarden);
        }
        if (hasPond) {
            //Decorate the garden with a pond if the user chooses
            decoratedGarden = new PondDecorator(decoratedGarden, theGarden);
        }
        decoratedGarden.decorate();
    }

    @Override
    public void decorate() {
    }

    /**
     * Returns a random flower from the garden.
     * @return a random flower, or null if there are no flowers
     */
    public static Flower getRandomFlower() {
        if (flowers.isEmpty()) {
            return null;
        }
        int random = (int) (Math.random() * flowers.size());
        return flowers.get(random);
    }

    public static ArrayList<Flower> getFlowers() {
        return flowers;
    }

    public static ArrayList<AbstractBee> getBees() {
        return bees;
    }

    public static ArrayList<ImageView> getTrees() {
        return trees;
    }

    public static ArrayList<ImageView> getWeeds() {
        return weeds;
    }

    public static ImageView getPond() {
        return pond;
    }

    public static void setPond(ImageView pond) {
        Garden.pond = pond;
    }

    private int randomX() {
        return (int) (Math.random() * (GARDEN_WIDTH - AbstractBee.BEE_WIDTH));
    }

    private int randomY() {
        return (int) (Math.random() * (GARDEN_HEIGHT - AbstractBee.BEE_WIDTH));
    }

    /**
     * Moves all the bees in the Garden once
     */
    public void moveBees() {
        if (bees.isEmpty()) {
            System.out.println("All bees have died.");
        } else {
            try {
                for (AbstractBee bee : bees) {
                    bee.move();
                }
            } catch (ConcurrentModificationException e) {
                System.out.println("A Bee has died.");
            }
        }
    }
}