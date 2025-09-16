/*
* Course: SWE2410-121
* Spring 2025
* Broken Threads
* Name: Kaiden Pollesch
* Created 4/3/2025
*/
package part4;

import java.util.LinkedList;
import java.util.List;

/**
* Course: SWE2410-121
* Spring 2025
* Class ThreadingApp Purpose: To understand and learn how to use threads
*
* @author polleschk
* SWE2410-121 Laboratory Assignment
* @version created on 4/3/2025 10:42 AM
*/
public class ThreadingApp {
    private List<Integer> theList;

    /**
     * Method to add elements to the list
     * @param count the number of elements to add
     */
    public void addElements(int count) {
        synchronized (this) {
            for (int i = 0; i < count; i++) {
                theList.add(i);
            }
        }
    }

    public static void main(String[] args) {
        ThreadingApp app = new ThreadingApp();
        Thread secondaryThread = new Thread(() -> app.addElements(10000));
        secondaryThread.start();
        app.addElements(10000);
        try {
            secondaryThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Size of the list: " + app.theList.size());
        System.out.println("Contents of the list: " + app.theList);
    }

    /**
     * Constructor for ThreadingApp
     */
    public ThreadingApp() {
        theList = new LinkedList<>();
    }
}