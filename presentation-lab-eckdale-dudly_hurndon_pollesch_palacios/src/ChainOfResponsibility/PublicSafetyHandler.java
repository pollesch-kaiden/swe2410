/*
 * Course: SWE2410-121
 * Spring 2025
 * Presentation Lab
 * Name: Team 5
 * Created 4/8/2025
 */
package ChainOfResponsibility;

/**
 * Course: SWE2410-121
 * Spring 2025
 * Class PublicSafetyHandler Purpose: Handle the room request of a public safety officer
 *
 * @author polleschk & hurndonf
 * SWE2410-121 Laboratory Assignment
 * @version created on 4/8/2025 9:41 PM
 */
public class PublicSafetyHandler implements AccessHandler {
    private AccessHandler nextHandler;
    private final GUIHandler guiHandler;

    public PublicSafetyHandler(GUIHandler guiHandler) {
        this.guiHandler = guiHandler;
    }

    @Override
    public void setNextHandler(AccessHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(AccessRequest request) {
        if ("Public Safety".equalsIgnoreCase(request.getUserRole())) {
            System.out.println("Access granted to Public Safety for " + request.getRoom());
            guiHandler.setStatusLabel("Access granted for " + request.getUserRole() + " to " + request.getRoomName(), "green");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Access denied for " + request.getUserRole() + " to " + request.getRoom());
            guiHandler.setStatusLabel("Access denied for " + request.getUserRole() + " to " + request.getRoomName(), "red");
        }
    }
}
