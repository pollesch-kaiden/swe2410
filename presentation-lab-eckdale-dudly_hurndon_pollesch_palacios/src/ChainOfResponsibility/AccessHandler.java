/*
 * Course: SWE2410-121
 * Spring 2024-2025
 * File header contains class AccessHandler
 * Name: Team 5
 * Created 4/8/2025
 */
package ChainOfResponsibility;

/**
 * Course SWE2410-121
 * Spring 2024-2025
 * Class AccessHandler Purpose: Defines the methods for the handlers
 *
 * @author polleschk & eckdale-dudleyc
 * @version created on 4/8/2025 6:29 PM
 */
public interface AccessHandler {
    /**
     * Sets the next handler in the chain
     *
     * @param handler the next handler
     */
    void setNextHandler(AccessHandler handler);
    /**
     * Handles the access request
     *
     * @param request the access request
     */
    void handleRequest(AccessRequest request);
}
