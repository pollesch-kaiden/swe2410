/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * LaserBeam
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.scene.image.Image;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * LaserBeam purpose: Represents the beam of light moving from the crab to a coconut; can hit only falling objects.
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class LaserBeam extends IslandObject implements Observer {
    private static final int WIDTH = 10; // must be updated with image
    private static final Image laserImage = new Image("file:images/laser-1.png");

    public LaserBeam(Sky sky, int eyeHeight, int crabCenterX) {
        super(sky, crabCenterX, eyeHeight, WIDTH, laserImage);
        sky.getHitEventSubject().attach(this);
    }

    public int hittable_height() {
        return y + WIDTH;
    }

    @Override
    public boolean canHit(IslandObject other) {
        return other.isFalling();
    }

    @Override
    public void step() {
        y -= 5;
        display();

        for (HittableIslandObject hittable : containingSky.getHittableObjects()) {
            if (this.canHit(hittable) && this.isTouching(hittable)) {
                System.out.println("Laser hit a coconut! Removing both...");

                containingSky.getHitEventSubject().notifyAllObservers("coconutDestroyed", 1);
                containingSky.scheduleForDeletion(hittable);
                containingSky.scheduleForDeletion(this);
                return;  // Stop further checks after hit
            }
        }
        if (y < 0) {
            containingSky.scheduleForDeletion(this);
        }
    }

    @Override
    public void onHit() {
        containingSky.getHitEventSubject().detach(this);
        containingSky.scheduleForDeletion(this);
    }

    @Override
    public void update(String event, int value) {
        if (event.equals("coconutDestroyed")) {
            containingSky.scheduleForDeletion(this);
            containingSky.getHitEventSubject().detach(this);
        }
    }
}
