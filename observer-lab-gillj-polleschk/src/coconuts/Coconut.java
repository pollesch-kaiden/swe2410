/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Cococnut
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Coconut purpose: Represents the falling object that can kill crabs.
 * If hit by laser, the coconut disappears.
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class Coconut extends HittableIslandObject implements Observer {
    private static final int WIDTH = 50;
    private static final Image coconutImage = new Image("file:images/coco-1.png");

    public Coconut(Sky sky, int x) {
        super(sky, x, 0, WIDTH, coconutImage);
        sky.getHitEventSubject().attach(this);
    }

    @Override
    public void step() {
        y += 2;
        display();
        if (isTouching(containingSky.getCrab())) {
            containingSky.getHitEventSubject().notifyAllObservers("crabHit", 1);
        }
    }

    @Override
    public boolean isFalling() {
        return true;
    }

    @Override
    public void onHit() {
        PauseTransition delay = new PauseTransition(Duration.seconds(0.5));
        delay.setOnFinished(e -> {
            containingSky.getHitEventSubject().detach(this);
            containingSky.scheduleForDeletion(this);
        });
        delay.play();
    }

    @Override
    public void update(String event, int value) {
        if (event.equals("coconutDestroyed")) {
            containingSky.scheduleForDeletion(this);
            containingSky.getHitEventSubject().detach(this);
        }
    }

    public void fallToGround() {
        while (y < 250) {
            y += 2;
            display();
        }
        containingSky.scheduleForDeletion(this);
    }
}
