/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * HitEventSubject
 * Name: gillj & polleschk
 * Created 2/27/2025
 */
package coconuts;

import java.util.ArrayList;
import java.util.List;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * HitEventSubject purpose: Implements the Observer Pattern, notifies
 * game events (crab hit, coconut destroyed).
 *
 * @author gillj & polleschk
 * SWE2410-121 Laboratory Assignment #6
 * @version created on 2/27/2025
 */
public class HitEventSubject implements Subject {
    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyAllObservers(String event, int value) {
        System.out.println("Notifying all observers of event: " + event);
        List<Observer> observersCopy = new ArrayList<>(observers);
        for (Observer observer : observersCopy) {
            observer.update(event, value);
        }
    }
}
