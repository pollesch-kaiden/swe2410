/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Crab
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.scene.image.Image;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Crab purpose: Represents the object that shoots down coconuts but can be hit by coconuts. Killing the
 * crab ends the game
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class Crab extends HittableIslandObject implements Observer {
    private static final int WIDTH = 50; // assumption: height and width are the same
    private static final Image crabImage = new Image("file:images/crab-1.png");

    public Crab(Sky sky, int skyHeight, int islandWidth) {
        super(sky, islandWidth / 2, skyHeight, WIDTH, crabImage);
        sky.getHitEventSubject().attach(this);
    }

    @Override
    public void step() {
        // do nothing
    }

    // Captures the crab crawling sideways
    public void crawl(int offset) {
        x += offset;
        display();
    }

    @Override
    public void onHit() {
        containingSky.getHitEventSubject().notifyAllObservers("crabHit", 1);
        containingSky.getHitEventSubject().detach(this);
        containingSky.scheduleForDeletion(this);
        containingSky.stopGeneratingCoconuts();
        for (IslandObject obj : containingSky.getAllObjects()) {
            if (obj instanceof Coconut) {
                ((Coconut) obj).fallToGround();
            }
        }

    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    @Override
    public void update(String event, int value) {
        if (event.equals("crabHit")) {
            containingSky.getHitEventSubject().detach(this);
            containingSky.scheduleForDeletion(this);
            containingSky.stopGeneratingCoconuts();
            containingSky.getSkyPane().getChildren().remove(containingSky.getCrab().getImageView());
        }
    }
}
