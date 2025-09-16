/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Sky
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

// https://stackoverflow.com/questions/42443148/how-to-correctly-separate-view-from-model-in-javafx

import javafx.scene.layout.Pane;

import java.util.Collection;
import java.util.LinkedList;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Sky purpose: Manages all island objects including detecting when objects hit
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class Sky {
    private final Collection<IslandObject> allObjects = new LinkedList<>();
    private final Collection<HittableIslandObject> hittableObjects = new LinkedList<>();
    private final Collection<IslandObject> scheduledForRemoval = new LinkedList<>();
    private final int height, width;
    private final int DROP_INTERVAL = 40;
    private final int MAX_TIME = 100;
    private Pane skyPane;
    private Crab theCrab;
    private Beach theBeach;
    private final HitEventSubject hitEventSubject = new HitEventSubject();
    /* game play */
    private int coconutsInFlight = 0;
    private int gameTick = 0;
    private boolean gameOver = false;
    private boolean crabDead = false;

    public Sky(int height, int width, Pane skyPane) {
        this.height = height;
        this.width = width;
        this.skyPane = skyPane;

        this.theCrab = new Crab(this, height, width);
        registerObject(theCrab);
        skyPane.getChildren().add(theCrab.getImageView());

        this.theBeach = new Beach(this, height + 60, width);
        registerObject(theBeach);
        if (theBeach.getImageView() != null)
            System.out.println("Unexpected image view for beach");
    }

    public Pane getSkyPane() {
        return this.skyPane;
    }

    public void shootLaser() {
        if (theCrab != null) {
            int laserX = theCrab.getX() + (theCrab.getWidth() / 2) - 1;
            int laserY = theCrab.getY() - 10;
            LaserBeam laserBeam = new LaserBeam(this, laserY, laserX);
            registerObject(laserBeam);
            skyPane.getChildren().add(laserBeam.getImageView());
        }
    }

    private void registerObject(IslandObject object) {
        allObjects.add(object);
        if (object.isHittable()) {
            hittableObjects.add((HittableIslandObject) object);
        }
    }

    public void tryDropCoconut() {
        if (!gameOver && gameTick % DROP_INTERVAL == 0 && !crabDead) {
            coconutsInFlight += 1;
            Coconut c = new Coconut(this, (int) (Math.random() * width));
            registerObject(c);
            skyPane.getChildren().add(c.getImageView());
        }
        gameTick++;
    }

    public Crab getCrab() {
        return theCrab;
    }

    public int getHeight() {
        return height;
    }

    public Collection<IslandObject> getAllObjects() {
        return allObjects;
    }

    public void killCrab() {
        theCrab = null;
    }

    public void advanceOneTick() {
        if (gameOver && crabDead && coconutsInFlight == 0) return;

        for (IslandObject o : allObjects) {
            o.step();
            o.display();
        }
        // see if objects hit; the hit itself is something you will add
        // you can't change the lists while processing them, so collect
        //   items to be removed in the first pass and remove them later
        scheduledForRemoval.clear();

        for (IslandObject thisObj : allObjects) {
            for (HittableIslandObject hittable : hittableObjects) {
                if (thisObj.canHit(hittable) && thisObj.isTouching(hittable)) {

                    hittable.onHit();

                    scheduledForRemoval.add(hittable);
                    skyPane.getChildren().remove(hittable.getImageView());
                    scheduledForRemoval.add(thisObj);
                    skyPane.getChildren().remove(thisObj.getImageView());

                    if (hittable instanceof Crab) {
                        hitEventSubject.notifyAllObservers("crabHit", 1);
                        crabDead = true;
                        stopGeneratingCoconuts();
                    }
                }
            }
            if (thisObj instanceof Coconut && thisObj.isTouching(theBeach)) {
                theBeach.onHit();
                scheduledForRemoval.add(thisObj);
                skyPane.getChildren().remove(thisObj.getImageView());
            }
            if (crabDead) {
                killCrab();
            }
        }
        for (IslandObject obj : scheduledForRemoval) {
            allObjects.remove(obj);
            hittableObjects.remove(obj);
            skyPane.getChildren().remove(obj.getImageView());
        }
        scheduledForRemoval.clear();
    }

    public HitEventSubject getHitEventSubject() {
        return hitEventSubject;
    }

    public void scheduleForDeletion(IslandObject islandObject) {
        if (allObjects.contains(islandObject)) {
            scheduledForRemoval.add(islandObject);
        }
    }

    public boolean done() {
        return coconutsInFlight == 0 && gameTick >= MAX_TIME;
    }

    public void stopGeneratingCoconuts() {
        gameOver = true;
    }

    public Collection<HittableIslandObject> getHittableObjects() {
        return hittableObjects;
    }
}
