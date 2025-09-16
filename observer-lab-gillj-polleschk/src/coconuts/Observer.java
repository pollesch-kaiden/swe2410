/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Observer
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Observer purpose: Implemented by the IslandObjects to react to events.
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public interface Observer {
    void update(String event, int value);
}
