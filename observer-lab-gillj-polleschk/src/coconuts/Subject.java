/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * Subject
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Subject purpose: Defines methods for observer management
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public interface Subject {
    void attach(Observer o);

    void detach(Observer o);

    void notifyAllObservers(String event, int value);
}
