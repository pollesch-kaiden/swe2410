/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * File header contains class TeacherHandler
 * Name: Team 5
 * Created 4/8/2025
 */

package ChainOfResponsibility;
/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Class TeacherHandler Purpose: Is the handler for teachers.
 *
 * @author polleschk & eckdale-dudleyc
 * @version created on 4/8/2025 6:30 PM
 */
public class TeacherHandler implements AccessHandler {
    private AccessHandler nextHandler;
    private final GUIHandler guiHandler;

    /**
     * Constructor for TeacherHandler
     * @param guiHandler the GUIHandler instance to update the status label
     */
    public TeacherHandler(GUIHandler guiHandler) {
        this.guiHandler = guiHandler;
    }

    @Override
    public void setNextHandler(AccessHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(AccessRequest request) {
        if ("Teacher".equalsIgnoreCase(request.getUserRole()) && (request.getRoom().startsWith("F"))) {
            System.out.println("Access granted to Teacher for " + request.getRoom());
            guiHandler.setStatusLabel("Access granted for " + request.getUserRole() + " to " + request.getRoomName(), "green");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Access denied for " + request.getUserRole() + " to " + request.getRoom());
            guiHandler.setStatusLabel("Access denied for " + request.getUserRole() + " to " + request.getRoomName(), "red");
        }
    }
}