/*
 * Course: SWE2410-121
 * Spring 2025
 * Lab 5 - Decorator Pattern Bee Lab
 * Name: Kaiden Pollesch
 * Created 2/21/2025
 */
package gardenlab5.gardendecorator;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class TreeDecorator Purpose: The tree decorator class to add trees to the garden
 *
 * @author polleschk
 * SWE2410-121 Laboratory Assignment
 * @version created on 2/20/2025 11:55 PM
 */
public class TreeDecorator extends GardenDecorator {
    private static final String TREE_IMAGE_PATH = "file:Pine-tree.png";
    private static final int TREE_WIDTH = 100;
    private final int numTrees;
    private final Pane gardenPane;

    /**
     * Constructor for the GardenDecorator class
     *
     * @param decoratedGarden the garden to be decorated
     * @param numTrees the number of trees to add
     * @param gardenPane the pane to add the trees to
     */
    public TreeDecorator(GardenInterface decoratedGarden, int numTrees, Pane gardenPane) {
        super(decoratedGarden);
        this.numTrees = numTrees;
        this.gardenPane = gardenPane;
    }

    @Override
    public void decorate() {
        super.decorate();
        Image treeImage = new Image(TREE_IMAGE_PATH);
        for (int i = 0; i < numTrees; i++) {
            ImageView treeView = new ImageView(treeImage);
            treeView.setPreserveRatio(true);
            treeView.setFitWidth(TREE_WIDTH);
            treeView.setLayoutX(randomX());
            treeView.setLayoutY(randomY());
            Garden.getTrees().add(treeView);
            gardenPane.getChildren().add(treeView);
        }
    }

    private int randomX() {
        return (int) (Math.random() * (Garden.GARDEN_WIDTH - TREE_WIDTH));
    }

    private int randomY() {
        return (int) (Math.random() * (Garden.GARDEN_HEIGHT - TREE_WIDTH));
    }
}
