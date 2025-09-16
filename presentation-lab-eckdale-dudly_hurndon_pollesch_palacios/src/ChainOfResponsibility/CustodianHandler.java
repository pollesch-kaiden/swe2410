/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * File header contains class CustodianHandler
 * Name: Team 5
 * Created 4/8/2025
 */
package ChainOfResponsibility;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Class CustodianHandler Purpose: Is the handler for custodians.
 *
 * @author polleschk & hurndonf
 * @version created on 4/8/2025 6:31 PM
 */
public class CustodianHandler implements AccessHandler {
    private AccessHandler nextHandler;
    private final GUIHandler guiHandler;

    /**
     * Constructor for CustodianHandler
     * @param guiHandler the GUIHandler instance to update the status label
     */
    public CustodianHandler(GUIHandler guiHandler) {
        this.guiHandler = guiHandler;
    }


    @Override
    public void setNextHandler(AccessHandler handler) {
        this.nextHandler = handler;
    }

    @Override
    public void handleRequest(AccessRequest request) {
        if ("Custodian".equalsIgnoreCase(request.getUserRole()) && (request.getRoom().contains("C"))) {
            System.out.println("Access granted to Custodian for " + request.getRoom());
            guiHandler.setStatusLabel("Access granted for " + request.getUserRole() + " to " + request.getRoomName(), "green");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Access denied for " + request.getUserRole() + " to " + request.getRoom());
            guiHandler.setStatusLabel("Access denied for " + request.getUserRole() + " to " + request.getRoomName(), "red");
        }
    }
}