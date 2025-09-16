/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Beach
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Beach purpose: Catches (hits) coconuts and increases the coconut score
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class Beach extends IslandObject {
    private final Sky containingSky;

    public Beach(Sky sky, int skyHeight, int islandWidth) {
        super(sky, 0, skyHeight, islandWidth, null);
        this.containingSky = sky;
        // System.out.println("Beach at y = " + this.y);
    }

    @Override
    public void step() { /* do nothing */ }

    @Override
    public void onHit() {
        containingSky.getHitEventSubject().notifyAllObservers("coconutHitBeach", 1);
    }
}