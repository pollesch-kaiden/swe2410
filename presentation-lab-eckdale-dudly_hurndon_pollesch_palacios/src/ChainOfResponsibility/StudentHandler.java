/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * File header contains class StudentHandler
 * Name: Team 5
 * Created 4/8/2025
 */
package ChainOfResponsibility;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Class StudentHandler Purpose: Is the handler for students.
 *
 * @author polleschk & eckdale-dudleyc
 * @version created on 4/8/2025 6:30 PM
 */
public class StudentHandler implements AccessHandler {
    private AccessHandler nextHandler;
    private final GUIHandler guiHandler;

    /**
     * Constructor for StudentHandler
     * @param guiHandler the GUIHandler instance to update the status label
     */
    public StudentHandler(GUIHandler guiHandler) {
        this.guiHandler = guiHandler;
    }

    @Override
    public void setNextHandler(AccessHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(AccessRequest request) {
        if ("Student".equalsIgnoreCase(request.getUserRole()) && (request.getRoom().startsWith("S"))) {
            System.out.println("Access granted to Student for " + request.getRoom());
            guiHandler.setStatusLabel("Access granted for " + request.getUserRole() + " to " + request.getRoomName(), "green");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Access denied for " + request.getUserRole() + " to " + request.getRoom());
            guiHandler.setStatusLabel("Access denied for " + request.getUserRole() + " to " + request.getRoomName(), "red");
        }
    }
}