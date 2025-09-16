/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * HittableIslandObject
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import javafx.scene.image.Image;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * HittableIslandObject purpose: Represents Island Objects which can be hit.
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public abstract class HittableIslandObject extends IslandObject implements Observer {
    public HittableIslandObject(Sky sky, int x, int y, int width, Image image) {
        super(sky, x, y, width, image);
    }

    public boolean isHittable() {
        return true;
    }

    public abstract void onHit();
}
