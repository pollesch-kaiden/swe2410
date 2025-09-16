/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * IslandObject
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * IslandObject purpose: Represents an object in the game, either something coming from the island or falling on it.
 * Each island object has a location and can determine if it hits another island object.
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public abstract class IslandObject {
    protected final int width;
    protected final Sky containingSky;
    protected int x, y;
    ImageView imageView = null;

    public IslandObject(Sky sky, int x, int y, int width, Image image) {
        containingSky = sky;
        if (image != null) {
            imageView = new ImageView(image);
            imageView.setPreserveRatio(true);
            imageView.setFitWidth(width);
        }
        this.x = x;
        this.y = y;
        this.width = width;
        display();
        //System.out.println(this + " left " + left() + " right " + right());
    }

    protected ImageView getImageView() {
        return imageView;
    }

    public void display() {
        if (imageView != null) {
            imageView.setLayoutX(x);
            imageView.setLayoutY(y);
        }
    }

    public boolean isHittable() {
        return false;
    }

    protected int hittable_height() {
        return 0;
    }

    public boolean isGroundObject() {
        return false;
    }

    public boolean isFalling() {
        return false;
    }

    public boolean canHit(IslandObject other) {
        return false;
    }

    public boolean isTouching(IslandObject other) {
        int leftA = this.x;
        int rightA = this.x + this.width;
        int leftB = other.x;
        int rightB = other.x + other.width;

        boolean horizontallyAligned = (rightA >= leftB && leftA <= rightB);

        int thisBottom = this.y + this.width;
        int otherTop = other.y;

        boolean verticallyAligned = (thisBottom >= otherTop && thisBottom <= otherTop + 3);

        return horizontallyAligned && verticallyAligned;
    }

    public abstract void step();

    public abstract void onHit();
}
